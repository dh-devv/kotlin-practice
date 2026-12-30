
class Student(val id: Int, val name: String) {
    companion object {
        var nextId: Int = 1

        fun create(name: String): Student {
            return Student(nextId++, name)
        }
    }

    fun printInfo() {
        println("ID: $id, Name: $name")
    }
}

fun main() {
    println(Student.nextId) // 객체를 생성하지않고도 접근할 수 있다.

    val student1 = Student.create("dongheon") // return Student(nextId++, name) 가 실행되고 id, name 이 반환된다.
    val student2 = Student.create("test")


    student1.printInfo() 
    student2.printInfo()

    println("Next ID: ${Student.nextId}")
}
