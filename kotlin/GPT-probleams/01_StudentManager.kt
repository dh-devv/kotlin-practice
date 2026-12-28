
fun printStatus(name: String, age: Int, average: Float, student: Boolean, major: String) {
    println("이름: ${name}")
    println("나이: ${age}")
    println("평균 점수: ${average}")
    println("재학생 여부: ${student}")
    println("과목: ${major}")
}

fun main() {
    val name: String = "동헌"
    var age: Int = 17
    val average: Float = 92.5F
    val student: Boolean = true
    val major: String = "Computer"
    
    println("==== 학생 정보 ====\n")
    printStatus(name, age, average, student, major)
    println("\n==== 점수 변경 ====")
}