// Utils.kt
package ir.zilbir.gelengeden.utils

import java.text.NumberFormat
import java.util.*

fun formatCurrency(amount: Long): String {
    val formatter = NumberFormat.getInstance(Locale("fa", "IR"))
    return formatter.format(amount) + " تومان"
}