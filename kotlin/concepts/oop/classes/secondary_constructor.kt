
    // 보조 생성자 : consstructor 라는 키워드를 통해 정의한다.

class Student(val name: String) {
    var age: Int = 0
    var major: String? = null
    var grade: Int = 1

    init {
        println("Student init block: name - $name\n")
    }

        // 매개 변수의 개수에 따라 보조 생성자의 실행 여부가 결정된다.
        // this(name) 을 사용하여 다음 생성자를 실행할 수 있도록 함.
        
    constructor(name: String, age: Int) : this(name) {
        println("Student secondary constructor 1: name - $name, age - $age\n")
        this.age = age
    }

    constructor(name: String, major: String, grade: Int) : this(name, 0) {
        println("Student secondary constructor 2: name - $name, major - $major, grade - $grade\n")
        this.major = major
        this.grade = grade
    }

    constructor(name: String, major: String) : this(name) {
        println("Student secondary constructor 3: name - $name, major - $major (default value)\n")
        this.major = major
    }

    fun printInfo() {
        println("\nname - $name")
        println("age - $age")
        println("major - ${major ?: "Not determined"}")
        println("grade - $grade")
    }
}

fun main() {
    val student1 = Student("Alice")
    val student2 = Student("Bob", 20)
    val student3 = Student("Charlie", "Computer Science", 3)

    println(" ")

    student1.printInfo()
    student2.printInfo()
    student3.printInfo()
}