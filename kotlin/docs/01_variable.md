# 변수와 초기화

변수는 값을 담아 두는 이름 있는 공간입니다. Kotlin에서는 값을 바꿀 수 있는지에 따라 `val`과 `var`를 사용합니다.

## `val`과 `var`

| 키워드 | 다시 대입 | 언제 사용하나요? |
| --- | --- | --- |
| `val` | 할 수 없음 | 값이 바뀌지 않을 때 |
| `var` | 할 수 있음 | 값이 바뀌어야 할 때 |

```kotlin
fun main() {
    val name = "민수" // 한 번 정한 값을 다시 대입할 수 없음
    var age = 17      // 나중에 다른 값을 대입할 수 있음

    age = 18
    println("$name, $age")
}
```

가능하면 `val`을 먼저 사용하고, 값을 바꿔야 할 때 `var`로 선언하세요.

## 타입과 초기값

변수에는 숫자, 문자열 같은 값의 종류인 **타입**이 있습니다. Kotlin은 대입한 값으로 타입을 알아낼 수 있어 대부분 직접 적지 않아도 됩니다.

```kotlin
val name = "민수" // String 타입으로 추론
var age = 17      // Int 타입으로 추론
```

타입을 직접 적을 수도 있습니다. 변수는 사용하기 전에 값을 받아야 합니다.

```kotlin
val score: Int
score = 100
println(score)
```

한 번 정해진 변수의 타입은 바뀌지 않습니다. 예를 들어 `age`가 `Int`라면 문자열을 대입할 수 없습니다.

## `val`과 객체

`val`은 변수에 다른 값을 다시 대입하지 못하게 합니다. 하지만 그 변수가 담고 있는 객체의 내용까지 항상 고정하는 것은 아닙니다.

```kotlin
val names = mutableListOf("민수")
names.add("지수") // 리스트 내용은 변경 가능

// names = mutableListOf("영희") // names에 새 리스트를 대입할 수는 없음
```

## 클래스의 프로퍼티

클래스 안에 선언한 변수는 그 객체의 상태를 나타내는 **프로퍼티**라고 부릅니다. 아래에서 `name`과 `age`가 `Person`의 프로퍼티입니다.

```kotlin
class Person {
    val name = "민수"
    var age = 17
}

fun main() {
    val person = Person()
    println(person.name)

    person.age = 18
}
```

## 나중에 초기화하기

대부분의 경우 선언할 때 값을 정하면 됩니다. 처음에는 `lateinit`이나 `by lazy`를 외우기보다, **값을 바로 준비할 수 없는 경우가 있다**는 정도만 알아 두세요.

### `lateinit var`

`lateinit`은 프로퍼티를 먼저 선언하고, 나중에 직접 값을 넣을 때 사용합니다. 초기화하기 전에 읽으면 오류가 발생하므로, 값을 넣은 뒤에 사용해야 합니다.

```kotlin
class User {
    lateinit var name: String
}

fun main() {
    val user = User()
    user.name = "민수" // 직접 초기화
    println(user.name)
}
```

`lateinit`은 `var`와 null을 허용하지 않는 객체 타입에 사용합니다. `Int` 같은 기본 숫자 타입이나 `String?`에는 사용할 수 없습니다.

### `by lazy`

`by lazy`는 값을 처음 사용할 때 계산하고, 그 결과를 저장해 다음부터 재사용합니다. `val` 프로퍼티에 사용합니다.

```kotlin
class User {
    val greeting: String by lazy {
        println("인사말 준비")
        "안녕하세요"
    }
}

fun main() {
    val user = User()         // 아직 인사말을 만들지 않음
    println(user.greeting)   // 처음 읽을 때 만들고 출력
    println(user.greeting)   // 저장해 둔 값을 다시 사용
}
```

정리하면:

- `val`: 다시 대입할 수 없는 변수
- `var`: 다시 대입할 수 있는 변수
- `lateinit`: 나중에 직접 값을 넣을 프로퍼티
- `by lazy`: 처음 읽을 때 값을 만들 프로퍼티
