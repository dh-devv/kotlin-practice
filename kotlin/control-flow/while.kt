
fun main() {
    var i = 0

    while ( i < 3 ) {
        println(i)
        i++
    }

    // do - while -> 한 번 반복문을 실행하고 조건 묻기
    var a = 0
    var b = 0

    do {
        println("do-while")
        b++
    } while ( b < a ) // false 이므로 반복문 종료
}