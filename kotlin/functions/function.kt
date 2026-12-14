
fun hello() {
    return println("Hello, World!")
}

/*
fun sum(x: Int, y: Int): Int {
    return x + y
}
*/

fun sum(x: Int, y: Int) = x + y // 반환 타입 추론 가능

fun printMessage(message: String, prefix: String = "Info") {

    // $ 를 사용해 매개변수 값에 접근하기
    println("[$prefix] $message")
}

fun main() {
    
    hello()
    println(sum(3, 5))
    printMessage("This is a test message.")
    printMessage("This is a warning message.", "Warning")
}