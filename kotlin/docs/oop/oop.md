# 객체 지향 프로그래밍

객체 지향 프로그래밍(Object-Oriented Programming, OOP)은 프로그램을 객체들의 협력으로 구성하는 방식입니다. 객체는 **상태**를 나타내는 프로퍼티와 **동작**을 나타내는 함수를 함께 가질 수 있습니다.

## 주요 특징

- **추상화**: 대상의 핵심 정보와 동작만 표현합니다.
- **은닉성(캡슐화)**: 내부 상태와 구현을 감추고, 필요한 기능만 외부에 제공합니다.
- **상속**: 기존 클래스의 특성을 물려받아 확장합니다.
- **다형성**: 같은 타입으로 서로 다른 구현을 다룰 수 있습니다.

## 객체 만들기

```kotlin
class Lamp {
    var isOn: Boolean = false
        private set

    fun turnOn() {
        isOn = true
    }
}

fun main() {
    val lamp = Lamp()
    lamp.turnOn()
    println(lamp.isOn) // true
}
```

`Lamp` 객체는 `isOn` 상태와 조명을 켜는 `turnOn` 동작을 가집니다. 상태를 직접 변경하지 않고 함수를 통해 조작하도록 하면 객체가 자신의 규칙을 관리할 수 있습니다.
