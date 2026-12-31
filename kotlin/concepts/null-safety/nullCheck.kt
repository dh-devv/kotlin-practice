
var name: String? = null    // ? 를 붙여 null 허용 타입으로 선언

fun initName() {
    name = "Kotlin"
}

fun printName() {
    if (name != null) {             // name이 null이 아닌 경우에만 출력
        println("name: $name")
    }
    else {
        println("이름이 정의되지 않음")
    }
}

fun main() {
    printName()
    initName()
    printName()
}