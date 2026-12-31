
fun main() {
    val num1: Int = 1
    val num2: Int = 2

    val result = if ( num1 > num2 ) "집 가기 싫다." else "집 가고 싶다."
    println("나는 지금 ${result}")

    val score = 80

    val grade = if ( score >= 90 ) "A"
                else if ( score >= 80 ) "B"
                else if ( score >= 70 ) "C"
                else "F"
    
    println("당신의 등급은 ${grade}")
}