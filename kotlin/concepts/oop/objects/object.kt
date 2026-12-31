
data class Student(val name: String, val major: String, var grade: Int)

object StudentManager {
    private val students = mutableListOf<Student>()

    fun addStudent(student: Student) {
        students.add(student)
        println("${student.name} 은/는 저장이 완료되었습니다.")
    }

    fun getStudentByName(name: String): Student? {
        return students.find { it.name == name}
    }

    fun getAllStudents(): List<Student> {
        return students.toList()
    }

    fun updateStudentGrade(name: String, newGrade: Int) {
        val student = getStudentByName(name)

        student?.let {
            it.grade = newGrade
            println("${it.name} 의 학년이 ${it.grade} 로 변경됨")
        } ?: println("${name} 을 찾을 수 없습니다.")
    }
}

fun main() {
    val student1 = Student("test", "Computer Science", 3)
    val student2 = Student("dong", "Math", 2)

    StudentManager.addStudent(student1)
    StudentManager.addStudent(student2)

    println(StudentManager.getAllStudents())

    StudentManager.updateStudentGrade("test", 4)

    val foundStudent = StudentManager.getStudentByName("heon")
    println(foundStudent)
}