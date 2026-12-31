// 상품 가격 목표

fun main() {
    val product = mutableMapOf("keyboard" to 50000, "mouse" to 25000, "monitor" to 150000)
    var i = 1
    var total = 0

    for ( (name, price) in product ) {
        println("$i, $name = $price")
        total += price
        i++
    }
    println("합계: $total")   
}