
fun main() {
    val obj = "Hello"

    val result = when (obj) {

        "1" -> "One" // obj가 1일 경우
        "Hello" -> "Greeting" // obj가 Hello일 경우

        else -> "Unknown" // obj가 1도 Hello도 아닐 경우
    }

    println(result)
}