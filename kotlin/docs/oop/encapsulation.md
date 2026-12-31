# 은닉성(캡슐화)

은닉성은 객체의 내부 상태와 구현 세부 사항을 감추고, 외부에는 필요한 기능만 제공하는 것입니다. 상태를 임의로 바꾸지 못하게 하고 변경 규칙을 객체 안에 두면 데이터의 일관성을 지키기 쉽습니다.

## 프로퍼티 접근 제어하기

아래 예제에서 `grade`는 읽을 수 있지만 클래스 밖에서 직접 변경할 수 없습니다. 학년을 바꿀 때는 범위를 확인하는 `updateGrade`를 사용합니다.

```kotlin
class Student(
    val name: String,
    initialGrade: Int
) {
    var grade: Int = initialGrade
        private set

    fun updateGrade(newGrade: Int): Boolean {
        if (newGrade !in 1..4) {
            return false
        }

        grade = newGrade
        return true
    }
}

fun main() {
    val student = Student("민수", 2)

    println(student.updateGrade(3)) // true
    println(student.grade) // 3
    println(student.updateGrade(5)) // false
}
```

## 다형성

다형성은 같은 타입으로 서로 다른 구현을 사용할 수 있는 특징입니다. 호출하는 쪽은 공통 인터페이스에 의존하고, 실제 동작은 전달된 객체의 구현에 따라 달라집니다.

```kotlin
interface Greeter {
    fun greet()
}

class KoreanGreeter : Greeter {
    override fun greet() {
        println("안녕하세요!")
    }
}

class EnglishGreeter : Greeter {
    override fun greet() {
        println("Hello!")
    }
}

fun sayHello(greeter: Greeter) {
    greeter.greet()
}

fun main() {
    sayHello(KoreanGreeter())
    sayHello(EnglishGreeter())
}
```
