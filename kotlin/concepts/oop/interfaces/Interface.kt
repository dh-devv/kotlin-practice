
interface Greeter {
    fun greet(name: String)
}

class FriendlyGreeter : Greeter {
    override fun greet(name: String) {
        println("안녕하세요, $name!")
    }
}

fun main() {
    val greeter = FriendlyGreeter()
    greeter.greet("민수")
}

