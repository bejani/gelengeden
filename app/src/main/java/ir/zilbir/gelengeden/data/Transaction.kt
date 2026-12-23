// Transaction.kt
package ir.zilbir.gelengeden.data

enum class TransactionType {
    INCOME, EXPENSE
}

data class Transaction(
    val id: Int,
    val title: String,
    val amount: Long,
    val type: TransactionType,
    val category: String,
    val date: String,
    val icon: String = "💰"
)

// ✅ مدیریت دسته‌بندی‌ها
object CategoryManager {
    // دسته‌بندی‌های پیش‌فرض
    private val defaultIncomeCategories = listOf(
        "حقوق" to "💼",
        "پروژه" to "💻",
        "هدیه" to "🎁",
        "سرمایه‌گذاری" to "📈",
        "فروش" to "🛍️",
        "سایر" to "💰"
    )

    private val defaultExpenseCategories = listOf(
        "خوراک" to "🛒",
        "مسکن" to "🏠",
        "حمل و نقل" to "🚗",
        "آموزش" to "📚",
        "تفریح" to "🎬",
        "پوشاک" to "👕",
        "بهداشت" to "🏥",
        "سایر" to "💸"
    )

    // ذخیره‌سازی دسته‌بندی‌ها (در آینده با Room)
    private var incomeCategories = defaultIncomeCategories.toMutableList()
    private var expenseCategories = defaultExpenseCategories.toMutableList()

    fun getIncomeCategories(): List<Pair<String, String>> = incomeCategories
    fun getExpenseCategories(): List<Pair<String, String>> = expenseCategories

    fun getCategories(type: TransactionType): List<Pair<String, String>> {
        return if (type == TransactionType.INCOME) getIncomeCategories() else getExpenseCategories()
    }

    fun getCategoryIcon(category: String, type: TransactionType): String {
        val categories = getCategories(type)
        return categories.find { it.first == category }?.second ?: "📌"
    }

    fun addCategory(type: TransactionType, name: String, icon: String) {
        if (type == TransactionType.INCOME) {
            if (!incomeCategories.any { it.first == name }) {
                incomeCategories.add(name to icon)
            }
        } else {
            if (!expenseCategories.any { it.first == name }) {
                expenseCategories.add(name to icon)
            }
        }
    }

    fun removeCategory(type: TransactionType, name: String) {
        // جلوگیری از حذف دسته‌بندی "سایر"
        if (name == "سایر") return

        if (type == TransactionType.INCOME) {
            incomeCategories.removeAll { it.first == name }
        } else {
            expenseCategories.removeAll { it.first == name }
        }
    }

    fun editCategory(type: TransactionType, oldName: String, newName: String, newIcon: String) {
        if (type == TransactionType.INCOME) {
            val index = incomeCategories.indexOfFirst { it.first == oldName }
            if (index != -1 && oldName != "سایر") {
                incomeCategories[index] = newName to newIcon
            }
        } else {
            val index = expenseCategories.indexOfFirst { it.first == oldName }
            if (index != -1 && oldName != "سایر") {
                expenseCategories[index] = newName to newIcon
            }
        }
    }

    // ریست به حالت پیش‌فرض
    fun resetToDefault() {
        incomeCategories = defaultIncomeCategories.toMutableList()
        expenseCategories = defaultExpenseCategories.toMutableList()
    }
}

// داده‌های نمونه (با استفاده از CategoryManager)
val sampleTransactions = listOf(
    Transaction(1, "حقوق ماهیانه", 35000000L, TransactionType.INCOME, "حقوق", "۱۴۰۵/۰۴/۱۸", "💼"),
    Transaction(2, "خرید مواد غذایی", 2850000L, TransactionType.EXPENSE, "خوراک", "۱۴۰۵/۰۴/۱۸", "🛒"),
    Transaction(3, "کرایه خانه", 7000000L, TransactionType.EXPENSE, "مسکن", "۱۴۰۵/۰۴/۱۷", "🏠"),
    Transaction(4, "پروژه برنامه‌نویسی", 5000000L, TransactionType.INCOME, "پروژه", "۱۴۰۵/۰۴/۱۶", "💻"),
    Transaction(5, "بنزین", 850000L, TransactionType.EXPENSE, "حمل و نقل", "۱۴۰۵/۰۴/۱۶", "⛽"),
    Transaction(6, "خرید کتاب", 620000L, TransactionType.EXPENSE, "آموزش", "۱۴۰۵/۰۴/۱۵", "📚"),
    Transaction(7, "پول تو جیبی", 2000000L, TransactionType.INCOME, "هدیه", "۱۴۰۵/۰۴/۱۴", "🎁"),
    Transaction(8, "سینما", 350000L, TransactionType.EXPENSE, "تفریح", "۱۴۰۵/۰۴/۱۴", "🎬"),
)