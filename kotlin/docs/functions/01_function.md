# 함수

함수는 특정 작업을 수행하는 코드 블록입니다. Kotlin에서는 `fun` 키워드로 함수를 선언합니다.

## 기본 문법

```kotlin
fun 함수명(매개변수명: 타입): 반환 타입 {
    // 함수 본문
}
```

매개변수가 여러 개라면 쉼표로 구분합니다. 반환 타입이 `Unit`인 함수는 값을 반환하지 않으며, `Unit`은 생략할 수 있습니다.

```kotlin
fun add(first: Int, second: Int): Int {
    return first + second
}

fun greet(name: String) {
    println("Hello, $name")
}

fun main() {
    println(add(4, 7))
    greet("Dongheon")
}
```
