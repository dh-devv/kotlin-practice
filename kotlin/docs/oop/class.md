# 클래스

클래스는 객체의 상태와 동작을 정의하는 틀입니다. Kotlin에서는 `class` 키워드로 선언하고, 생성자를 호출해 객체를 만듭니다.

## 클래스 선언과 객체 생성

```kotlin
class Student(
    val name: String,
    val major: String,
    val grade: Int
) {
    fun printInfo() {
        println("이름: $name")
        println("전공: $major")
        println("학년: $grade")
    }
}

fun main() {
    val student = Student("Foo", "Computer Science", 2)
    student.printInfo()
}
```

생성자 매개변수에 `val`이나 `var`를 붙이면 해당 매개변수로 프로퍼티를 선언할 수 있습니다. `val`은 읽기 전용이고, `var`는 값을 변경할 수 있습니다.

## Getter와 Setter

Kotlin 프로퍼티에는 기본 접근자가 제공됩니다.

- `val` 프로퍼티에는 값을 읽는 getter가 제공됩니다.
- `var` 프로퍼티에는 getter와 값을 변경하는 setter가 제공됩니다.

필요한 경우 접근자를 직접 정의할 수 있습니다. setter의 `value`는 새로 대입되는 값이며, `field`는 프로퍼티의 실제 값을 가리키는 backing field입니다.

```kotlin
var score: Int = 0
    set(value) {
        field = value.coerceIn(0, 100)
    }
```
