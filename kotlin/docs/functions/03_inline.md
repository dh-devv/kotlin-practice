# 인라인 함수

`inline` 함수는 함수와 람다 인수를 호출 지점에 삽입하도록 컴파일러에 요청합니다. 람다 호출의 오버헤드를 줄이는 데 도움이 될 수 있지만, 함수 본문이 호출 지점마다 복사될 수 있으므로 필요한 경우에 사용합니다.

```kotlin
inline fun measure(block: () -> Unit) {
    println("시작")
    block()
    println("종료")
}

fun main() {
    measure {
        println("작업 수행")
    }
}
```

인라인 함수에 전달된 람다에서는 바깥 함수의 `return`을 사용할 수 있습니다. 람다를 다른 함수에 전달하거나 객체에 저장하는 등 인라인할 수 없는 방식으로 사용하려면 `noinline`을 사용합니다. 이런 방식으로 사용할 람다에서 바깥 함수의 `return`을 금지하려면 `crossinline`을 지정합니다.
