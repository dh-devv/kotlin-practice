
fun calculateTotal(price: Int, count: Int): Int {
    return price * count
}

fun calculateDiscount(total: Int, rate: Double): Int {
    return (total * rate).toInt()
}

fun printProduct(name: String, price: Int, count: Int) {
    println("$name 를 $count 개 구입했다. = $price")
}

fun main() {
    val name = "keyboard"
    val price = 50000
    val count = 2
    val discountRate = 0.1

    val totalPrice = calculateTotal(price, 2)
    val discountAmount = calculateDiscount(totalPrice, discountRate)
    val finalPrice = totalPrice - discountAmount

    printProduct("keyboard", finalPrice, 2)
}