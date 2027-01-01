package com.gelengeden.app.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.util.TypedValue
import android.widget.RemoteViews
import com.gelengeden.app.GelengedenApp
import com.gelengeden.app.MainActivity
import com.gelengeden.app.R
import com.gelengeden.app.data.Transaction
import com.gelengeden.app.data.TransactionType
import com.gelengeden.app.data.WidgetAppearanceManager
import com.gelengeden.app.ui.util.formatMoney
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Calendar
import kotlin.math.abs

/** Builds and pushes the financial summary home-screen widget. */
object BalanceWidgetUpdater {

    private data class WidgetSummary(
        val balance: Double,
        val todayExpense: Double,
        val monthExpense: Double,
        val topExpenseCategory: String?,
        val topExpenseAmount: Double,
        val previousMonthExpense: Double,
        val latestTransaction: Transaction?,
        val sevenDayNet: Double
    )

    suspend fun refreshFromDatabase(context: Context) {
        val app = context.applicationContext as? GelengedenApp ?: return
        val summary = withContext(Dispatchers.IO) {
            buildSummary(app.repository.getAllTransactionsOnce())
        }
        withContext(Dispatchers.Main) {
            updateAll(context, summary)
        }
    }

    suspend fun refreshFromDatabase(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        if (appWidgetIds.isEmpty()) return
        val app = context.applicationContext as? GelengedenApp ?: return
        val summary = withContext(Dispatchers.IO) {
            buildSummary(app.repository.getAllTransactionsOnce())
        }
        withContext(Dispatchers.Main) {
            updateWidgets(context, appWidgetManager, appWidgetIds, summary)
        }
    }

    private fun updateAll(context: Context, summary: WidgetSummary) {
        val appWidgetManager = AppWidgetManager.getInstance(context)
        val ids = appWidgetManager.getAppWidgetIds(
            ComponentName(context, BalanceWidgetProvider::class.java)
        )
        updateWidgets(context, appWidgetManager, ids, summary)
    }

    private fun updateWidgets(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray,
        summary: WidgetSummary
    ) {
        if (appWidgetIds.isEmpty()) return
        val views = buildRemoteViews(context, summary)
        appWidgetIds.forEach { id -> appWidgetManager.updateAppWidget(id, views) }
    }

    private fun buildSummary(transactions: List<Transaction>): WidgetSummary {
        val now = Calendar.getInstance()
        val todayStart = startOfDay(now)
        val monthStart = startOfMonth(now)
        val previousMonthStart = (monthStart.clone() as Calendar).apply {
            add(Calendar.MONTH, -1)
        }
        val sevenDayStart = (todayStart.clone() as Calendar).apply {
            add(Calendar.DAY_OF_YEAR, -6)
        }
        val currentMonth = transactions.filter { it.dateMillis >= monthStart.timeInMillis }
        val previousMonth = transactions.filter {
            it.dateMillis >= previousMonthStart.timeInMillis &&
                it.dateMillis < monthStart.timeInMillis
        }
        val today = transactions.filter { it.dateMillis >= todayStart.timeInMillis }
        val sevenDays = transactions.filter { it.dateMillis >= sevenDayStart.timeInMillis }
        val currentMonthExpenses = currentMonth.filter { it.type == TransactionType.EXPENSE }
        val categoryTotals = currentMonthExpenses
            .groupingBy { it.category }
            .fold(0.0) { total, transaction -> total + transaction.amount }
            .maxByOrNull { it.value }

        return WidgetSummary(
            balance = transactions.sumOf {
                if (it.type == TransactionType.INCOME) it.amount else -it.amount
            },
            todayExpense = today.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount },
            monthExpense = currentMonthExpenses.sumOf { it.amount },
            topExpenseCategory = categoryTotals?.key,
            topExpenseAmount = categoryTotals?.value ?: 0.0,
            previousMonthExpense = previousMonth.filter { it.type == TransactionType.EXPENSE }
                .sumOf { it.amount },
            latestTransaction = transactions.maxByOrNull { it.dateMillis },
            sevenDayNet = sevenDays.sumOf {
                if (it.type == TransactionType.INCOME) it.amount else -it.amount
            }
        )
    }

    private fun startOfDay(source: Calendar): Calendar = (source.clone() as Calendar).apply {
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }

    private fun startOfMonth(source: Calendar): Calendar = startOfDay(source).apply {
        set(Calendar.DAY_OF_MONTH, 1)
    }

    private fun buildRemoteViews(context: Context, summary: WidgetSummary): RemoteViews {
        val views = RemoteViews(context.packageName, R.layout.widget_balance)
        val appearance = WidgetAppearanceManager.load(context)
        val muted = (appearance.primaryColor and 0x00FFFFFF) or 0xB0000000.toInt()
        views.setInt(R.id.widget_root, "setBackgroundColor", appearance.backgroundColor)
        listOf(
            R.id.widget_app_name,
            R.id.widget_header_hint,
            R.id.widget_balance_label,
            R.id.widget_today_expense_label,
            R.id.widget_month_expense_label,
            R.id.widget_details_label,
            R.id.widget_top_category_value,
            R.id.widget_month_comparison_value,
            R.id.widget_balance_trend_value
        ).forEach { id -> views.setInt(id, "setTextColor", muted) }
        listOf(
            R.id.widget_balance_value,
            R.id.widget_last_transaction_value
        ).forEach { id -> views.setInt(id, "setTextColor", appearance.primaryColor) }
        listOf(
            R.id.widget_today_expense_value,
            R.id.widget_month_expense_value
        ).forEach { id -> views.setInt(id, "setTextColor", appearance.accentColor) }

        setTextSize(views, appearance.fontSizeSp * 0.75f,
            R.id.widget_app_name,
            R.id.widget_header_hint,
            R.id.widget_balance_label,
            R.id.widget_today_expense_label,
            R.id.widget_month_expense_label,
            R.id.widget_details_label)
        setTextSize(views, appearance.fontSizeSp * 1.35f, R.id.widget_balance_value)
        setTextSize(views, appearance.fontSizeSp, R.id.widget_today_expense_value, R.id.widget_month_expense_value)
        setTextSize(views, appearance.fontSizeSp * 0.82f,
            R.id.widget_top_category_value,
            R.id.widget_month_comparison_value,
            R.id.widget_last_transaction_value,
            R.id.widget_balance_trend_value)

        views.setTextViewText(R.id.widget_balance_value, formatMoney(summary.balance))
        views.setTextViewText(R.id.widget_today_expense_value, formatMoney(summary.todayExpense))
        views.setTextViewText(R.id.widget_month_expense_value, formatMoney(summary.monthExpense))
        views.setTextViewText(
            R.id.widget_top_category_value,
            summary.topExpenseCategory?.let {
                context.getString(
                    R.string.widget_top_category_value,
                    it,
                    formatMoney(summary.topExpenseAmount)
                )
            } ?: context.getString(R.string.widget_no_category)
        )
        views.setTextViewText(
            R.id.widget_month_comparison_value,
            monthComparison(context, summary.monthExpense, summary.previousMonthExpense)
        )
        views.setTextViewText(
            R.id.widget_last_transaction_value,
            summary.latestTransaction?.let {
                context.getString(
                    R.string.widget_last_transaction_value,
                    it.title,
                    formatMoney(if (it.type == TransactionType.INCOME) it.amount else -it.amount)
                )
            } ?: context.getString(R.string.widget_no_transactions)
        )
        views.setTextViewText(
            R.id.widget_balance_trend_value,
            context.getString(
                if (summary.sevenDayNet >= 0) R.string.widget_trend_positive
                else R.string.widget_trend_negative,
                formatMoney(abs(summary.sevenDayNet))
            )
        )

        val openApp = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            openApp,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        views.setOnClickPendingIntent(R.id.widget_root, pendingIntent)
        return views
    }

    private fun setTextSize(views: RemoteViews, sizeSp: Float, vararg ids: Int) {
        ids.forEach { id ->
            views.setTextViewTextSize(id, TypedValue.COMPLEX_UNIT_SP, sizeSp)
        }
    }

    private fun monthComparison(context: Context, current: Double, previous: Double): String = when {
        previous == 0.0 && current == 0.0 -> context.getString(R.string.widget_comparison_no_expense)
        previous == 0.0 -> context.getString(R.string.widget_comparison_no_previous)
        current > previous -> context.getString(
            R.string.widget_comparison_more,
            formatMoney(current - previous)
        )
        current < previous -> context.getString(
            R.string.widget_comparison_less,
            formatMoney(previous - current)
        )
        else -> context.getString(R.string.widget_comparison_same)
    }
}
