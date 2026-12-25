# Set

`Set`은 중복된 값을 저장하지 않는 컬렉션입니다. 같은 값을 여러 번 넣어도 한 번만 저장됩니다.

## 만들기

`setOf()`는 읽기 전용 `Set`을, `mutableSetOf()`는 수정할 수 있는 `MutableSet`을 만듭니다.

```kotlin
fun main() {
    val numbers = setOf(1, 2, 2, 3)
    println(numbers) // [1, 2, 3]

    val mutableNumbers = mutableSetOf(4, 5)
}
```

## 요소 확인과 변경

`MutableSet`에서는 요소를 추가하거나 제거할 수 있습니다. 이미 있는 값을 추가하면 Set은 그대로 유지됩니다.

```kotlin
fun main() {
    val numbers = mutableSetOf(1, 2, 3)

    numbers.add(3)    // 이미 있으므로 변화 없음
    numbers.add(4)    // 새 요소 추가
    numbers.remove(1) // 요소 제거

    println(2 in numbers) // true
    println(numbers)      // [2, 3, 4]
}
```

Set은 요소의 위치나 중복 횟수가 중요하지 않을 때 사용합니다. 순서가 중요하다면 `List`를 고려하세요.
