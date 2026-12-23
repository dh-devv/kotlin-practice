# 연산자

## 범위 연산자

범위를 만들고 반복하거나 값이 범위에 포함되는지 확인할 때 사용합니다.

| 표현식 | 의미 | 예시 |
| --- | --- | --- |
| `1..5` | 양 끝을 모두 포함 | `1, 2, 3, 4, 5` |
| `1 until 5` | 끝 값은 제외 | `1, 2, 3, 4` |
| `5 downTo 1` | 1씩 감소하는 범위 | `5, 4, 3, 2, 1` |
| `1..10 step 2` | 지정한 간격으로 증가 | `1, 3, 5, 7, 9` |

```kotlin
for (i in 1..5) println(i)
for (i in 5 downTo 1) println(i)
for (i in 1..10 step 2) println(i)
```

`in`은 범위에 포함되는지 확인하고, `!in`은 포함되지 않는지 확인합니다.

```kotlin
println(3 in 1..5)    // true
println(7 !in 1..5)   // true
```

## 멤버 접근 연산자

객체의 프로퍼티나 함수에 접근하고, nullable 값의 null 여부에 따라 안전하게 처리할 때 사용합니다.

| 연산자 | 의미 |
| --- | --- |
| `.` | 멤버에 접근 |
| `?.` | 값이 null이 아닐 때만 멤버에 접근 |
| `?:` | 왼쪽 값이 null이면 기본값 사용 |

```kotlin
val length = "Hello".length       // . : 문자열의 length에 접근

var name: String? = null
println(name?.length)             // ?. : null이면 null 반환

name = "홍길동"
println(name?.length)             // 값이 있으면 length 반환

val displayName = name ?: "default" // ?: : name이 null이면 기본값 사용
```

## 논리 연산자

Boolean 값이나 조건을 조합해 `true` 또는 `false` 결과를 만듭니다.

| 연산자 | 의미 | 예시 |
| --- | --- | --- |
| `&&` | AND: 둘 다 참이면 참 | `true && false` → `false` |
| `||` | OR: 하나라도 참이면 참 | `true || false` → `true` |
| `!` | NOT: 참·거짓을 반대로 바꿈 | `!true` → `false` |

```kotlin
val hasTicket = true
val isAdult = false

println(hasTicket && isAdult) // false
println(hasTicket || isAdult) // true
println(!hasTicket)           // false
```

`&&`와 `||`는 결과가 왼쪽 값만으로 결정되면 오른쪽 조건을 평가하지 않습니다. `and`와 `or`는 함수 형태의 연산자로, 두 피연산자를 모두 평가합니다.

## 비교 연산자

값의 크기나 동등 여부를 비교해 Boolean 결과를 만듭니다.

| 연산자 | 의미 |
| --- | --- |
| `<`, `<=` | 작다, 작거나 같다 |
| `>`, `>=` | 크다, 크거나 같다 |
| `==`, `!=` | 값이 같다, 다르다 |

```kotlin
val age = 20

println(age >= 18)       // true
println(age == 20)       // true
println(age != 10)       // true
println("Kotlin" < "kotlin") // 문자열 비교
```

`==`는 객체의 내용이 같은지 비교합니다. `===`와 `!==`는 두 참조가 같은 객체를 가리키는지 비교합니다.

```kotlin
val first = listOf(1, 2)
val second = listOf(1, 2)

println(first == second)  // true: 내용이 같음
println(first === second) // false: 서로 다른 객체
```