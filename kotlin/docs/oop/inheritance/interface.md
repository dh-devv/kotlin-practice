# 인터페이스

인터페이스는 클래스가 제공할 기능의 규칙(계약)을 정의합니다. 클래스는 하나 이상의 인터페이스를 구현할 수 있습니다.

- `interface` 키워드로 선언합니다.
- 인터페이스는 직접 객체로 만들 수 없고 생성자도 가질 수 없습니다.
- 멤버의 기본 접근 제한자는 `public`입니다.
- 구현되지 않은 함수와 프로퍼티는 구현 클래스가 `override`해야 합니다. 인터페이스에 기본 구현이 있는 멤버는 재정의하지 않아도 됩니다.
- 프로퍼티를 선언할 수 있지만, 인터페이스 자체에는 값을 저장하는 backing field가 없습니다.

## 인터페이스 구현하기

`Greeter`는 인사 기능을 정의하고, `FriendlyGreeter`가 그 동작을 구현합니다.

```kotlin
interface Greeter {
    fun greet(name: String)
}

class FriendlyGreeter : Greeter {
    override fun greet(name: String) {
        println("안녕하세요, $name!")
    }
}

fun main() {
    val greeter: Greeter = FriendlyGreeter()
    greeter.greet("민수")
}
```

인터페이스 타입으로 객체를 다루면 구현 클래스가 달라져도 공통 기능을 같은 방식으로 호출할 수 있습니다.
