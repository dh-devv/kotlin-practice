
class People {
    lateinit var name: String

    fun printName() {
        if (::name.isInitialized) {
            println(name)
        }else {
            println("이름이 입력되지 않음")
        }
    }
}

fun gcd(n1: Int, n2: Int): Int {  // 두 수의 최대공약수를 구하는 함수 ( 리턴값: Int )
    val minVal: Int     // 작은 수 
    var gcdVal: Int = 1       // 최대공약수

    if ( n1 > n2 ) minVal = n2
    else minVal = n1

    for (i in 2..minVal ) {
        if ( n1 % i == 0 && n2 % i == 0) {
            if ( gcdVal < i ) gcdVal = i
        }
    }

    return gcdVal
}


fun main() {
    val test = People()
    test.printName()  // 이름이 입력되지 않음
    
    test.name = "동헌"
    test.printName()  // 이름이 출력

    val numbers: MutableList<Int> = mutableListOf(1,2,3,4,5)
    
    println("반복문 시작")
    for ( number in numbers ) {
        println(number)
    }

    println("")

    val n1 = 18
    val n2 = 6

    val gcd = gcd(n1, n2)
    println("두 수의 최대공약수: ${gcd}")

    
    val num = n2.toString()

    val result = when (num) {

        "1" -> "1입니다."
        "2" -> "2입니다."
        "6" -> "6입니다."

        else -> "숫자 없음"
    }

    println("n2는 ${result}")
}