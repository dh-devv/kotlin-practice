fun main() {
    val basePrice: Int = 10000
    val months = 6
    val discountRate = 0.1

    val totalPrice = basePrice * months
    val discountAmount = totalPrice * discountRate
    val finalPrice = totalPrice - discountAmount
    val isOver50000 = finalPrice >= 50000

    println("기본금: $basePrice")
    println("개월 수: $months")
    println("할인율: $discountRate")
    println("할인 전 금액: $totalPrice")
    println("할인 금액: $discountAmount")
    println("최종 금액: $finalPrice")
    println("50000원 이상 여부: $isOver50000")
}