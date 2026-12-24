# List

`List`는 순서가 있는 데이터 묶음입니다. 같은 위치의 요소는 인덱스로 접근합니다.

## List와 MutableList

| 종류 | 요소 추가/삭제 | 요소 변경 |
| --- | --- | --- |
| `List` | 불가능 | 불가능 |
| `MutableList` | 가능 | 가능 |

```kotlin
val readOnly = listOf("월", "화", "수")
val mutable = mutableListOf("월", "화", "수")
```

`readOnly`라는 이름은 읽기 전용을 뜻하지만, 실제로는 `List` 인터페이스로 참조된다는 의미입니다.

## 읽기 전용 List

`listOf()`로 요소를 바꿀 수 없는 리스트를 만듭니다.

```kotlin
fun main() {
    val days = listOf(
        "월요일",
        "화요일",
        "수요일"
    )

    println(days[0])       // 월요일
    println(days.size)     // 3
    println("화요일" in days) // true
}
```

요소가 없는 리스트는 `emptyList()`로 만들 수 있습니다.

```kotlin
val empty: List<String> = emptyList()
```

## 자주 사용하는 메서드

```kotlin
fun main() {
    val days = listOf("월요일", "화요일", "목요일")

    println(days.contains("화요일")) // true
    println(days.indexOf("화요일"))  // 1

    days.forEach { day ->
        println(day)
    }

    val filtered = days.filter { it.startsWith("화") }
    println(filtered) // [화요일]
}
```

## MutableList

`mutableListOf()`로 만든 리스트는 요소를 추가하거나 제거할 수 있습니다.

```kotlin
fun main() {
    val days = mutableListOf("월요일", "화요일", "수요일")

    days[0] = "일요일"
    println(days) // [일요일, 화요일, 수요일]

    days.add("목요일")
    println(days) // [일요일, 화요일, 수요일, 목요일]

    days.removeAt(0)
    println(days) // [화요일, 수요일, 목요일]

    days.sort()
    println(days)

    days.reverse()
    println(days)

    days.clear()
    println(days.size) // 0
}
```