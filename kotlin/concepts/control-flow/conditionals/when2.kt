
fun main() {
    val score = 70

    val grade = when(score) {

            in 90..100 -> "A"
            in 80 until 90 -> "B"
            in 70 until 80 -> "C"
            else -> "D"
    }
    println("등급: ${grade}")
}