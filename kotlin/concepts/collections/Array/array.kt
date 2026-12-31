
fun main() {
    val testArray = arrayOf<Any?>(1, "2", 3.0, false, null) // Any? 를 안 붙일 경우 에러가 생긴다.
    val numbers = intArrayOf(1, 2, 3, 4, 5)

    for ( i in 0..4 ) {
        println("${testArray[i]}, ${numbers[i]}")
    }
// [i] == .get(i)

    println("\n람다\n")
    
    // lamda
    val lamda = Array(10) { index -> index + 1 }
    for ( i in lamda ) println(i)
}