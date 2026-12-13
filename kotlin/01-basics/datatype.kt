
fun main() {

    // 자료형 선언은 자유
    // 자료형의 첫 글자는 대문자로 시작한다.

    /*
    정수: Int, Long
    실수: Double, Float
    불 : Boolean
    문자 : Char
    문자열 : String
     */
    
    val name = "홍길동"  // 문자열 : String
    var age : Int = 17   // 정수 : Int
    var height = 170.0
    var weight : Float = 60.1f

    var bmi = weight / ((height / 100) * (height / 100))

    println("""
    이름: $name,
    나이: $age,
    키: $height,,
    몸무게: $weight,
    BMI: $bmi
    """)
}