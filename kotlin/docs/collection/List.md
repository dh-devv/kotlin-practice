# 컬렉션 ( collection )
- 여러 개의 데이터를 하나의 그룹으로 묶어 관리하는 자료 구조이다.

## 종류
- Array 
- List   ( 이 파일에서 설명하는 파트 )
- Set
- Map
- Sequence

---

# 종류
- List ( 불변 )
- MutableList ( 가변 )

| 특징 | 리스트 | 배열 |
| 순서 | 순서 유지 | 크기 고정 |
| 크기 변경 가능 | List: 불변, MutableList: 가변 | 고정 |
| 요소 변경 가능 | - | 항상 요소 수정 가능 |
| 사용 목적 | 동적 크기와 고급 컬렌션 기능 제공 | 고정된 크기의 배열 처리에 적합 |
| 메모리 관리 | 메모리 사용량 조정 가능 | 메모리 사용량 고정 |

## List ( 불변 리스트 )
- listOf()
- emptyList<T>   // 반환값을 null 대신에 사용할 수 있다.

```kotlin
fun main() {
    val days = listOf("Monday", "Tuesday", j"Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
    val empty = emptyList<String>()
}

```kotlin
class DataProcessor {

    fun processdata(input: List<String?>): List<String> {
        return input ?: emptyList()
    }
}

class Repository {

    private var cacheResults: List<String> = emptyList()

    fun updateResults(newResults: List<String>?) {
        cachedResults = newResults ?: emptyList()
    }
}
```

```kotlin
fun testListMethods() {

    val days = listOf("Monday", "Tuesday", j"Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
    println(days[0])

    println(days.contains("Tuesday")) // true
    println(days.indexOf("Tuesday"))  // 3

    days.forEach { day ->
        println("Day: $day")
    }

    var filtered = days.filter { it.startsWith("T") }
    println(filtered) // [Tuesday, Thursday ]
}
```

## MutableList ( 가변 리스트 )
- 수정, 추가, 삭제, 정렬, 뒤집기, 모두 제거 등의 수행이 가능하다.

```kotlin
fun main() {
    val days = mutableListOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday")
    days[0] = "Sun"
    println("days[0] = ${days[0]}")

    days.add("Saturday")
    println("days[5] = ${days[5]}")         // 추가

    days.removeAt(0)
    println("days[0] = ${days[0]}")         // 삭제

    days.remove("Sunday")
    println("days[0] = ${days[0]}")         // 삭제

    days.sort()
    println("days = ${days}")               // 정렬

    days.reverse()
    println("days = ${days}")               // 정렬(반대)

    days.clear()
    println("days.size = ${days.siez}")     // 전부 삭제
}
```