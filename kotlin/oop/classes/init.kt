
    // 초기화 블록 : init

class Student(name: String, major: String, initialGrade: Int) {
    val name: String
    val major: String
    val grade: Int

    init {
        this.name = name.trim()     // 공백은 제거하기
        this.major = major.trim()
        this.grade = if ( initialGrade in 1..4) {
            initialGrade
        } else {
            1   // 범위 외의 숫자일 경우 1을 돌려준다.
        }
    }

    fun printInfo() {
        println("name: $name")
        println("major: $major")
        println("grade: $grade")
    }
}

fun main() {
    val student1 = Student("동헌", "Computer", 1)
    student1.printInfo()
}