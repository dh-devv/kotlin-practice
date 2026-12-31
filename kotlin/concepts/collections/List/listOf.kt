
fun main() {
    val numbers = listOf(1, 2, 3, 4, 5)     // 정수형 배열 선언
    // numbers.add(1)     --> 오류가 남

    val first = numbers.first()
    val last = numbers.last()

    val size = numbers.size

    println("${first}, ${last}, ${size}")   // 1, 5, 5
}