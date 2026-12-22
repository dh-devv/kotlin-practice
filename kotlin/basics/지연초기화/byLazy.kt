
class example {
    val name: String by lazy {
        println("초기화")
        "Kotlin"
    }
}

fun main( ){
    var test = example()
    // println(test) -> Kotlin.Unit


    println(test.name)  // 초기화Kotlin
    println(test.name) // Kotlin
}