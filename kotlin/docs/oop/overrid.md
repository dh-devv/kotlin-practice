# `override`

`override`는 상위 클래스나 인터페이스에 선언된 멤버를 하위 클래스에서 구현하거나 재정의할 때 사용합니다. 이 키워드를 붙이면 컴파일러가 실제로 재정의할 대상이 있는지 확인하므로, 이름이나 매개변수를 잘못 작성한 경우 오류를 알려줍니다.

## 상위 클래스의 멤버 재정의

Kotlin에서는 클래스와 멤버가 기본적으로 상속이나 재정의를 허용하지 않습니다. 상속할 클래스와 재정의할 멤버에 `open`을 붙여야 합니다.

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
    val dog = Dog()
    dog.speak()
}
```

`Dog`는 `Animal`을 상속하고, `speak`를 재정의합니다. 상위 클래스의 함수와 이름 및 매개변수는 같아야 합니다.

## 인터페이스 멤버 구현

인터페이스에 선언된 멤버를 클래스에서 구현할 때도 `override`를 사용합니다.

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

`override`로 재정의한 멤버는 기본적으로 다시 재정의할 수 있습니다. 더 이상의 재정의를 막으려면 `final override`로 선언합니다.
