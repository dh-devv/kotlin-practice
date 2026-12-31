
class Example {
    lateinit var name: String

    fun initializeName() {
        name = "Kotlin"
    }

    fun printName() {
        if (::name.isInitialized) {  // 초기화 여부를 확인
            println(name)
        } else {
            println("Name is not initialized")
        }
    }

}

fun main() {
    val example = Example()
    example.printName() // Name is not initialized
    example.initializeName()
    example.printName() // Kotlin
}