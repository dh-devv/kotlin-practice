# 스코프 함수

스코프 함수는 객체를 임시 범위 안에서 사용하도록 돕습니다. 람다 안에서 객체를 참조하는 방법과 함수가 반환하는 값에 따라 적절한 함수를 선택합니다.

| 함수 | 람다 안의 객체 참조 | 반환값 |
| --- | --- | --- |
| `let` | `it` | 람다의 결과 |
| `run` | `this` | 람다의 결과 |
| `with` | `this` | 람다의 결과 |
| `apply` | `this` | 원래 객체 |
| `also` | `it` | 원래 객체 |

## 사용 예시

`let`은 객체를 인수로 변환하거나, 안전 호출(`?.`)과 함께 nullable 객체를 다룰 때 사용할 수 있습니다.

```kotlin
val length = "Kotlin".let { text ->
    text.length
}

val nullableName: String? = null
nullableName?.let { name ->
    println(name.length)
}
```

`run`과 `with`는 객체의 멤버를 여러 번 참조할 때 유용합니다. `run`은 객체에 호출하고, `with`는 객체를 인수로 전달합니다.

```kotlin
val description = "Kotlin".run {
    "문자열 길이: $length"
}

val message = with("Kotlin") {
    "문자열 길이: $length"
}
```

`apply`와 `also`는 객체를 설정하거나 부가 작업을 수행한 뒤 원래 객체를 반환하므로 호출을 연결할 때 사용할 수 있습니다.

```kotlin
val names = mutableListOf<String>().apply {
    add("Mina")
    add("Joon")
}.also {
    println("이름 개수: ${it.size}")
}
```
