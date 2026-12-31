
fun main() {
    // .. -> 시작값부터 끝값을 포함하는 범위
    val range = 1..5
    println(range)

    /*
    in -> 포함된다면
    !in -> 포함 안된다면
     */

    val alphabet = 3 in range // true
    val res = 5 !in range // false

    println("${alphabet} , ${res}")

    // downTO --> 값이 줄어드는 범위
    val downRange = 5 downTo 1

    // step --> 증강값
    val stepRange = 1..5 step 2

    // until --> 마지막 값을 포함 x
    val untilRange = 1 until 5
}