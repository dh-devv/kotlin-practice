# 변수 종류

Kotlin에서는 `val`과 `var`로 변수를 선언합니다. 두 키워드의 차이는 변수에 값을 다시 할당할 수 있는지입니다.

## 불변 변수: `val`

`val`로 선언한 변수에는 값을 한 번만 할당할 수 있습니다. 가능하면 기본적으로 `val`을 사용하고, 값이 바뀌어야 할 때 `var`를 사용합니다.

```kotlin
fun main() {
    val name = "변동헌"
    println(name)

    // name = "홍길동" // 컴파일 오류: 값을 다시 할당할 수 없음
}
```

지역 변수는 선언과 동시에 초기화하지 않아도 되지만, 사용하기 전에 반드시 값을 할당해야 합니다.

```kotlin
fun main() {
    val score: Int
    score = 100
    println(score)
}
```

`val`은 변수에 다른 값을 다시 할당하지 못하게 합니다. 하지만 가변 객체를 담고 있다면 객체의 내부 상태는 변경할 수 있습니다.

```kotlin
fun main() {
    val names = mutableListOf("민수")
    names.add("지수") // 가능

    // names = mutableListOf("영희") // 컴파일 오류: 다른 리스트를 할당할 수 없음
}
```

## 가변 변수: `var`

`var`로 선언한 변수에는 값을 다시 할당할 수 있습니다. 단, 변수의 타입은 처음 정해진 타입으로 유지됩니다.

```kotlin
fun main() {
    var age = 17
    println(age)

    age = 18
    println(age)
}
```

## 지연 초기화

객체의 프로퍼티를 선언할 때 바로 초기화하기 어려운 경우 `lateinit`이나 `by lazy`를 사용할 수 있습니다.

### `lateinit var`

`lateinit`은 초기화를 나중으로 미룰 수 있는 가변 프로퍼티를 선언합니다. 사용하기 전에 직접 값을 할당해야 하며, 초기화 전에 접근하면 오류가 발생합니다. null을 허용하지 않는 참조 타입 프로퍼티에 사용합니다.

```kotlin
class User {
    lateinit var name: String
}

fun main() {
    val user = User()
    user.name = "변동헌"
    println(user.name)
}
```

### `by lazy`

`by lazy`는 불변 프로퍼티의 초기화를 첫 접근 시점까지 미룹니다. 초기화 결과는 저장되어 이후 접근에서도 재사용됩니다.

```kotlin
class User {
    val greeting: String by lazy {
        println("greeting 초기화")
        "안녕하세요"
    }
}

fun main() {
    val user = User()
    println(user.greeting) // 처음 접근할 때 초기화
    println(user.greeting) // 저장된 값 재사용
}
```
