// 지출 한도 체커

data class SubscriptionItem(val title: String, val monthPrice: Int, val note: String?)

interface PaymentPolicy {   // 결제 정책
    fun canCharge(amount: Int): Boolean
}

class BudgetGuard(private val budget: Int = 100000): PaymentPolicy {

    init {
        println("예산: $budget")
    }

    var currentSpent = 0
    val discount = 0.03
    var usedGrace = false

    override fun canCharge(amount: Int): Boolean {

        val price = currentSpent + amount
        if ( budget >= price ) {
            currentSpent += amount

            return true
        }
        else if ((budget*discount) >= (price-budget)) {
            val isTrue = GraceLimitPolicy()

            if (isTrue) {
                currentSpent += amount
                return true
            }
            else return false
        }
        else {
            println("잔액이 부족합니다.")
            return false
        }
    }

    fun GraceLimitPolicy(): Boolean {
        if ( usedGrace ) {
            return false
        }
        println("할인이 적용되었습니다.")

        usedGrace = true
        return true
    }
    fun getBudget() {
        if (budget-currentSpent <= 0) println("남은 예산은 0원입니다.")
        println("남은 예산은 ${budget - currentSpent} 입니다.")
    }

}

fun main() {
    val test1 = SubscriptionItem("test", 25000, null)
    val copyTest1 = test1.copy(title="copy", note="코틀린 어렵다 ㅜㅜ")

    val test2 = BudgetGuard()
    test2.canCharge(25000)

    test2.getBudget()
    test2.canCharge(75100)

    test2.getBudget()
}
