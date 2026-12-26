package com.gelengeden.app.sms

import com.gelengeden.app.data.TransactionType
import java.security.MessageDigest

/**
 * Parses only the financial facts required to create a local, user-reviewed draft.
 * The original SMS body is deliberately not retained in the pending transaction queue.
 */
data class ParsedBankSms(
    val amount: Double,
    val type: TransactionType
)

object BankSmsParser {

    private val transactionPattern = Regex(
        pattern = """(?im)(برداشت|واریز|واريز|بستانکار|بستانكار)\s*[:：-]?\s*([0-9۰-۹٠-٩,٬\s]+)"""
    )

    /** Bank Melli uses transfer labels with the sign after the amount. */
    private val signedTransferPattern = Regex(
        pattern = """(?im)(حواله\s+پل|حواله|انتقال)\s*[:：-]?\s*([0-9۰-۹٠-٩,٬\s]+)\s*([+-])"""
    )

    /**
     * Some bank messages omit a transaction label and put the signed amount on its own line.
     * Anchoring to a whole line avoids treating a positive "مانده" (balance) as an income.
     */
    private val signedAmountLinePattern = Regex(
        pattern = """(?m)^\s*([+-])\s*([0-9۰-۹٠-٩,٬\s]+)\s*$"""
    )

    /** Some banks append the sign after the amount, for example "10,000,000-". */
    private val trailingSignedAmountLinePattern = Regex(
        pattern = """(?m)^\s*([0-9۰-۹٠-٩,٬\s]+)\s*([+-])\s*$"""
    )

    /** Handles bank templates that put descriptive text between the transaction type and amount. */
    private val labeledAmountPattern = Regex(
        pattern = """(?im)(?:مبلغ\s*(?:تراکنش)?|amount)\s*[:：-]?\s*([0-9۰-۹٠-٩,٬\s]+)"""
    )

    private val debitHintPattern = Regex("(?i)(برداشت|خرید|پرداخت|debit|purchase|payment)")
    private val creditHintPattern = Regex("(?i)(واریز|واريز|بستانکار|بستانكار|دریافت|credit|deposit)")

    fun parse(body: String): ParsedBankSms? {
        val match = transactionPattern.find(body)
        if (match != null) {
            val type = when (match.groupValues[1]) {
                "برداشت" -> TransactionType.EXPENSE
                "واریز", "واريز", "بستانکار", "بستانكار" -> TransactionType.INCOME
                else -> return null
            }
            return parsedAmount(match.groupValues[2], type)
        }

        val transferMatch = signedTransferPattern.find(body)
        if (transferMatch != null) {
            val type = if (transferMatch.groupValues[3] == "-") {
                TransactionType.EXPENSE
            } else {
                TransactionType.INCOME
            }
            return parsedAmount(transferMatch.groupValues[2], type)
        }

        val labeledMatch = labeledAmountPattern.find(body)
        if (labeledMatch != null) {
            val type = when {
                creditHintPattern.containsMatchIn(body) -> TransactionType.INCOME
                debitHintPattern.containsMatchIn(body) -> TransactionType.EXPENSE
                else -> return null
            }
            return parsedAmount(labeledMatch.groupValues[1], type)
        }

        val signedMatch = signedAmountLinePattern.find(body)
        if (signedMatch != null) {
            val type = if (signedMatch.groupValues[1] == "-") {
                TransactionType.EXPENSE
            } else {
                TransactionType.INCOME
            }
            return parsedAmount(signedMatch.groupValues[2], type)
        }

        val trailingSignedMatch = trailingSignedAmountLinePattern.find(body) ?: return null
        val type = if (trailingSignedMatch.groupValues[2] == "-") {
            TransactionType.EXPENSE
        } else {
            TransactionType.INCOME
        }
        return parsedAmount(trailingSignedMatch.groupValues[1], type)
    }

    private fun parsedAmount(rawAmount: String, type: TransactionType): ParsedBankSms? {
        val amountDigits = normalizeDigits(rawAmount).filter { it.isDigit() }
        val amount = amountDigits.toLongOrNull()?.toDouble()?.takeIf { it > 0.0 } ?: return null
        return ParsedBankSms(amount = amount, type = type)
    }

    /**
     * Uses a stable digest so Android redelivery of the same SMS cannot generate duplicate drafts.
     */
    fun fingerprint(senderAddress: String, body: String, receivedAt: Long): String {
        val source = "${normalizeAddress(senderAddress)}|$receivedAt|${normalizeDigits(body)}"
        val digest = MessageDigest.getInstance("SHA-256").digest(source.toByteArray(Charsets.UTF_8))
        return digest.joinToString(separator = "") { byte -> "%02x".format(byte) }
    }

    fun senderMatches(configuredAddress: String, incomingAddress: String): Boolean {
        val configured = normalizeAddress(configuredAddress)
        val incoming = normalizeAddress(incomingAddress)
        if (configured.isBlank() || incoming.isBlank()) return false
        if (configured == incoming) return true

        // Phone-number senders can differ only by country-code formatting.
        val configuredDigits = configured.filter(Char::isDigit)
        val incomingDigits = incoming.filter(Char::isDigit)
        return configuredDigits.length >= 7 && incomingDigits.length >= 7 &&
            configuredDigits.takeLast(10) == incomingDigits.takeLast(10)
    }

    private fun normalizeAddress(value: String): String =
        normalizeDigits(value)
            .uppercase()
            .filter { it.isLetterOrDigit() || it == '+' }

    private fun normalizeDigits(value: String): String = buildString(value.length) {
        value.forEach { char ->
            append(
                when (char) {
                    in '۰'..'۹' -> '0' + (char - '۰')
                    in '٠'..'٩' -> '0' + (char - '٠')
                    else -> char
                }
            )
        }
    }
}
