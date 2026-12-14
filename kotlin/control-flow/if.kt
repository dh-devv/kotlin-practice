
fun main() {
    val d: Int
    val check = true

    if (check) {
        d = 1
    } else {
        d = 2
    }

    println(d) // 1

    val a = 1
    val b = 2

    // a > b 가 참이라면 a를 거짓이라면 b를 출력
    println(if (a > b) a else b) // 2
}