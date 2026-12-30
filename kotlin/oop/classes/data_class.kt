
/*
데이터 클래스
- 일반 클래스와 동일한 기능을 제공한다.
- 추가적인 멤버 함수가 자동으로 포함되어 있다.
 */


data class User(val name: String, val id: Int)
// toString() -> 클래스 인스턴스와 해당 속성을 읽기 쉬운 문자열로 출력
// equals() or == -> 클래스의 인스턴스를 비교
// copy() --> 다른 클래스의 인스턴스를 복사하여 생성

fun main() {
    val user = User("dongheon", 1)
    println(user) // User(name=dongheon, id=1)

    val secondUser = User("dongheon", 1)
    val thirdUser = User("korea", 2)

    println("user == secondUser: ${user == secondUser}") // true
    println("user == thirdUser: ${user == thirdUser}") // false

    println(user.copy())
    println(user.copy("copyUser"))

    println(user.copy(id = 3 ))
}

