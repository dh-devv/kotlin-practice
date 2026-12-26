# single-expression-function ( 단일 표현식 함수 )
- {} 없이 = 기호 뒤에 하나의 표현식으로 함수 본문을 정의하는 함수이다.

# 예시
```kotlin
fun hello(name: String): String = "hello ${name}"

fun foo() = println("bar")

fun main() {
    val message = hello("dongheon") //  hello dongheon
    println(message)

    foo()
}
```

- `vararg` : 가변 인수를 지원한다.
- 함수를 호출할 때는 정해진 개수의 인수를 전달해야 하는데 간혹 인수의 개수가 달라지는 경우가 있습니다.

```kotlin
fun hello(vararg names: String) {
    for ( name in names ) {
        println("hello ${name}")
    }
}
```