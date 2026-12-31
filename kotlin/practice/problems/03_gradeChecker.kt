
fun main() {
    val score = 85

    val grade = when(score) {
        in 90..100 -> "GOLD"
        in 80..89 -> "SILVER"
        in 70..79 -> "BRONZE"
        in 0..69 -> "BASIC"
        
        else -> "INVALID"
    }
    val message = "당신은 ${grade} 등급 입니다."

    println(message)
}