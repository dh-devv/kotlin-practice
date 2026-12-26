# 람다 표현식

람다는 이름 없이 사용할 수 있는 함수 표현식입니다. 람다의 매개변수는 `->` 왼쪽에, 실행할 본문은 오른쪽에 작성합니다. 본문의 마지막 표현식이 람다의 결과가 됩니다.

```kotlin
val add: (Int, Int) -> Int = { first, second ->
    first + second
}

fun main() {
    println(add(4, 7)) // 11
}
```

변수의 타입을 지정하면 람다 매개변수의 타입을 생략할 수 있습니다. 타입을 추론할 수 없는 경우에는 람다 매개변수에 타입을 직접 지정합니다.

## 후행 람다

함수의 마지막 매개변수가 함수 타입이면 람다를 괄호 밖에 작성할 수 있습니다. 이를 후행 람다(trailing lambda)라고 합니다.

```kotlin
fun repeatTwice(action: () -> Unit) {
    action()
    action()
}

fun main() {
    repeatTwice {
        println("실행")
    }
}
```
