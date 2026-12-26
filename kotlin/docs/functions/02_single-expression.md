# 단일 표현식 함수

함수 본문이 하나의 표현식으로 이루어진 경우, 중괄호와 `return` 대신 `=` 뒤에 표현식을 작성할 수 있습니다.

```kotlin
fun greet(name: String): String = "Hello, $name"

// 반환 타입은 표현식에서 추론할 수 있습니다.
fun printGreeting() = println(greet("Dongheon"))
```

표현식이 명확한 타입을 반환하면 반환 타입을 생략할 수 있습니다. 공개 API처럼 타입을 분명히 드러내고 싶을 때는 반환 타입을 직접 지정할 수 있습니다.

## 가변 인수

`vararg`를 사용하면 함수가 여러 개의 인수를 받을 수 있습니다. 함수 안에서 가변 인수는 배열처럼 사용할 수 있습니다.

```kotlin
fun greetAll(vararg names: String) {
    for (name in names) {
        println("Hello, $name")
    }
}

fun main() {
    greetAll("Mina", "Joon", "Ara")
}
```

일반 인수와 함께 사용할 때는 보통 가변 인수를 마지막 매개변수로 둡니다. 가변 인수 뒤에 다른 매개변수가 있다면, 호출 시 이름 지정 인수로 전달해야 합니다.
