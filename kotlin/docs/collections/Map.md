# Map

`Map`은 키(`key`)와 값(`value`)을 한 쌍으로 저장합니다. 키는 중복될 수 없으며, 키를 사용해 값을 찾습니다.

## 만들기

`mapOf()`는 읽기 전용 `Map`을, `mutableMapOf()`는 수정할 수 있는 `MutableMap`을 만듭니다.

```kotlin
fun main() {
    val scores = mapOf(
        "Alice" to 95,
        "Bob" to 87
    )

    val mutableScores = mutableMapOf(
        "Charlie" to 90
    )
}
```

## 값 찾기

대괄호 안에 키를 넣어 값을 가져옵니다. 없는 키를 조회하면 `null`을 반환합니다.

```kotlin
fun main() {
    val scores = mapOf("Alice" to 95, "Bob" to 87)

    println(scores["Alice"]) // 95
    println(scores["Eve"])   // null
    println("Bob" in scores) // true: 키가 있는지 확인
}
```

## 변경 가능한 Map

`MutableMap`은 새 항목을 추가하거나 기존 값을 바꾸고, 항목을 제거할 수 있습니다.

```kotlin
fun main() {
    val scores = mutableMapOf("Alice" to 95)

    scores["Bob"] = 87          // 추가
    scores["Alice"] = 98        // 값 변경
    scores.remove("Bob")        // 키와 값 제거

    println(scores)             // {Alice=98}
}
```

## 순회하기

키와 값을 함께 꺼내려면 `(key, value)` 형태로 받을 수 있습니다.

```kotlin
fun main() {
    val scores = mapOf("Alice" to 95, "Bob" to 87)

    for ((name, score) in scores) {
        println("$name: $score")
    }
}
```

자주 사용하는 확인 메서드는 `containsKey(key)`와 `containsValue(value)`입니다.
