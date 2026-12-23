
fun main() {
    println("반복문 시작 1 ~ 5")
    for ( i in 1..5 ) print("${i} ")

    // ------------------------------------------------

    println("\n반복문 시작 5 ~ 1, 2씩")
    for ( i in 5 downTo 1 step 2 ) print("${i} ")

    // ------------------------------------------------

    println("\n순회")

    val numbers: MutableList<Int> = mutableListOf(1, 2, 3, 4, 5)
    for ( number in numbers) {
        print("${number} ")
    }

    println()
    for ((index, number) in numbers.withIndex()) {  // .withIndex()  --> 인덱스 값과 요소 값을 같이 가져올 수 있다.
        println("$index: ${number}")
    }
}