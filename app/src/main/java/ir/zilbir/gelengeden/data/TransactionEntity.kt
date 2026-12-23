// data/TransactionEntity.kt
package ir.zilbir.gelengeden.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val amount: Long,
    val type: String,  // "INCOME" یا "EXPENSE"
    val category: String,
    val date: String,
    val icon: String = "💰"
)