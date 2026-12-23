

fun main() {
    var i: Int = 1
    val bool: Boolean = true

    // break : 반복을 종료한다.
    while ( bool ) {
        if ( i == 2 ) break   // -> 조건 만족시 while문 종료
        println(i)
        i++
    }
    println()

// -------------------------------------------------------------------
    
    // continue : 건너뛴다.
    for ( i in 1..10 ) {
        if ( i % 2 == 0 ) continue  // 2의 배수일 경우 다음 반복을 실행한다.
        println(i)
    }

// --------------------------------------------------------------------
    
    outer@ for ( i in 1..5 ) 
        for ( j in 1..5) {
            if ( i == 2 ) break@outer // i가 2일 경우 중첩된 반복을 전부 종료한다.
            print("($i, $j)")
        }
}