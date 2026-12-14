
fun main() {
    
    for (number in 1..5) {
        print(number) // 1 ~ 5 까지 출력
    }

    val cakes = listOf("carrot", "cheese", "chocolate")

    for ( cake in cakes) {
        println(cake)  // list 요소 하나씩 가져오기
    }
}