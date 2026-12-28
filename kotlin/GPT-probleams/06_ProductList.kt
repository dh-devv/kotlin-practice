
fun printProductList(productList: MutableList<String>) {
    for ( product in productList ) println(product)
}

fun main() {
    val productList = mutableListOf(
        "키보드",
        "마우스",
        "모니터"
    )

    productList.add("스피커")
    productList.remove("마우스")

    val count = productList.size

    printProductList(productList)
    print("상품 개수: $count")

}