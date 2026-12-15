
// kotlin 은 클래스와 객체를 이용한 객체지향 프로그래밍을 지원한다.

class Contact(val id: Int, var email: String = "example@gmail.com") { // 괄호 안 내용을 클래스 헤더 ( )
    
    fun printId() {
        println(id)
    }
}

fun main() {
    val object1 = Contact(1, "11@gmail.com")  // object1 : Contact 클래스의 인스턴스 (객체)

    println(object1.id) // 1
    object1.printId() // 1 --> 맴버 함수 호출
    
    println(object1.email) // 11@gmail.com

    object1.email = "12@gmail.com"
    println(object1.email) // 12@gmail.com

}