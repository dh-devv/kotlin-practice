
// Kotlin 은 null 허용 타입을 지원한다.

fun main() {

    var neverNull: String = "Hello Kotlin" // null 허용 X
    // neverNull = null // 컴파일 에러 발생

    // neverNull = null

    var nullable: String? = "Hello Kotlin" // null 허용 O  ( ? 를 붙여서 null 허용 타입으로 선언 )
    nullable = null // 정상 동작

    println(neverNull)
    println(nullable)

    var inferredNonNull = "Hello Kotlin" // null 허용 X
    // inferredNonNull = null // 컴파일 에러 발생

    fun strLength(notNull: String): Int {
        return notNull.length
    }

    println(strLength(neverNull))  // Hello Kotlin.length
    // println(strLength(nullable)) // 컴파일 에러 발생
}