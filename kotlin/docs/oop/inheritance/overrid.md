# `override`

`override`는 상위 클래스의 멤버를 재정의하거나 인터페이스의 멤버를 구현할 때 사용합니다. 컴파일러는 `override` 대상의 이름과 선언이 일치하는지 확인합니다.

## 상위 클래스의 멤버 재정의

Kotlin의 클래스와 멤버는 기본적으로 상속하거나 재정의할 수 없습니다. 상속할 클래스와 재정의할 멤버에 `open`을 붙여야 합니다.

```kotlin
open class Animal {
    open fun speak() {
        println("동물이 소리를 냅니다.")
    }
}

class Dog : Animal() {
    override fun speak() {
        println("멍멍!")
    }
}

fun main() {
    val animal: Animal = Dog()
    animal.speak() // 멍멍!
}
```

`Dog`는 `Animal`을 상속하고 `speak`를 재정의합니다. 상위 타입인 `Animal`로 참조해도 실제 객체의 구현인 `Dog.speak()`가 호출됩니다.

## 인터페이스 멤버 구현

인터페이스에 선언된 추상 멤버를 구현할 때도 `override`를 사용합니다.

```kotlin
interface ClickListener {
    fun onClick()
}

class Button : ClickListener {
    override fun onClick() {
        println("버튼을 클릭했습니다.")
    }
}
```

재정의한 멤버는 기본적으로 하위 클래스에서 다시 재정의할 수 있습니다. 더 이상의 재정의를 막으려면 `final override`로 선언합니다.
