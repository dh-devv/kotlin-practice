
fun main() {
    val List: MutableList<String> = mutableListOf("집 가고 싶다.", "코틀린", "안드로이드", "앱 개발")

    val boolean = List.contains("안드로이드")     // 포함여부
    val index = List.indexOf("코틀린")      // index 값

    println("${boolean}, ${index}\n")     // true, 1

    println("반복문 순회로 출력")
    for ( i in List ) println(i)
    
    println("\n")

    List.add("Kotlin")
    List.remove("집 가고 싶다.")

    println(List)
}