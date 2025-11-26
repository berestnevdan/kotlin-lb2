fun calculateCommission(
    cardType: String = "VK Pay",
    previousTransfers: Int = 0,
    transferAmount: Int
): Double {
    val maxLimitVKPay = 15000
    val maxMonthlyVKPay = 40000
    val maxLimitCards = 150000
    val maxMonthlyCards = 600000

    return when (cardType) {
        "VK Pay" -> {
            // Для VK Pay комиссия не взимается
            0.0
        }
        "MasterCard", "Maestro" -> {
            val totalTransfers = previousTransfers + transferAmount
            if (totalTransfers <= maxLimitCards) {
                0.0
            } else {
                val commissionPercent = 0.006 + 0.02 / 100
                val minCommission = 35.0
                val commission = transferAmount * commissionPercent
                if (commission < minCommission) minCommission else commission
            }
        }
        "Visa", "Мир" -> {
            val commissionPercent = 0.0075
            val minCommission = 35.0
            val commission = transferAmount * commissionPercent
            if (commission < minCommission) minCommission else commission
        }
        else -> {
            // Неизвестный тип карты, считаем как для обычных карт
            val commissionPercent = 0.0075
            val minCommission = 35.0
            val commission = transferAmount * commissionPercent
            if (commission < minCommission) minCommission else commission
        }
    }
}

fun main() {
    println("Введите тип карты (VK Pay, MasterCard, Maestro, Visa, МИР):")
    val cardType = readLine() ?: "VK Pay"

    println("Введите сумму предыдущих переводов в этом месяце (в рублях):")
    val prevTransfersInput = readLine()
    val previousTransfers = prevTransfersInput?.toIntOrNull() ?: 0

    println("Введите сумму текущего перевода (в рублях):")
    val transferAmountInput = readLine()
    val transferAmount = transferAmountInput?.toIntOrNull() ?: 0

    val commission = calculateCommission(cardType, previousTransfers, transferAmount)
    println("Комиссия: $commission рублей")
}