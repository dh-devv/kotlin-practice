# 인터페이스

인터페이스는 클래스가 제공해야 할 기능의 **규칙(계약)** 을 정의합니다. 인터페이스를 구현하는 클래스는 인터페이스에 선언된 추상 멤버를 반드시 구현해야 합니다.

- `interface` 키워드로 선언합니다.
- 인터페이스는 직접 객체로 만들 수 없고, 생성자를 가질 수 없습니다.
- 멤버의 기본 접근 제한자는 `public`입니다.
- 프로퍼티를 선언할 수 있지만, 값을 저장하는 backing field는 가질 수 없습니다. 구현 클래스가 프로퍼티 값을 제공해야 합니다.
- 클래스 하나가 여러 인터페이스를 구현할 수 있습니다.

## 인터페이스 구현하기

아래 예제에서 `Greeter`는 `greet` 기능을 요구합니다. `FriendlyGreeter`는 이 기능을 구현하고, `main` 함수에서 객체를 만들어 사용합니다.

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
    val greeter = FriendlyGreeter()
    greeter.greet("민수")
}
```

`override`는 인터페이스에 선언된 멤버를 구현하거나 재정의한다는 표시입니다.
