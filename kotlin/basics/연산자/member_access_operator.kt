
fun main() {
    // '.' : 멤버에 접근해 연산한다.
    val lenght = "Hello".length
    val isNull = null

    println(lenght)

    // ?. : null 이 아닌 경우에만 멤버에 접근한다.
    var name: String? = null
    println(name?.length)

    name = "홍길동"
    println(name.length)

    // ?: 표현이 null 인 경우 기본값을 제공한다.
    val res: String? =  isNull ?: "default"

    println(res)


}