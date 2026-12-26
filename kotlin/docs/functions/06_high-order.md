# 고차 함수

고차 함수는 함수를 인수로 받거나, 함수 자체를 반환하는 함수입니다. Kotlin에서 함수는 값처럼 변수에 저장하고 다른 함수에 전달하거나 반환할 수 있습니다.

아래 예제의 `operation`은 두 `Int`를 받아 `Int`를 반환하는 함수 타입입니다.

```kotlin
fun calculate(
    first: Int,
    second: Int,
    operation: (Int, Int) -> Int
): Int {
    return operation(first, second)
}

fun main() {
    val sum = calculate(3, 4) { first, second ->
        first + second
    }

    println(sum) // 7
}
```

`operation`이 마지막 매개변수이므로 호출할 때 람다를 괄호 밖에 작성할 수 있습니다. 이 문법을 후행 람다라고 합니다.
