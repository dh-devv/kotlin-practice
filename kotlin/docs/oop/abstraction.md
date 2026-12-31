# 추상성

추상화는 대상의 세부 사항을 모두 드러내기보다, 문제를 해결하는 데 필요한 핵심 정보와 동작만 표현하는 것입니다. 이를 통해 사용하는 쪽은 내부 구현을 몰라도 필요한 기능을 사용할 수 있습니다.

인터페이스와 추상 클래스는 공통으로 필요한 동작을 선언해 추상화를 표현하는 방법입니다.

## 인터페이스로 동작 추상화하기

`Shape`는 도형이 넓이를 제공해야 한다는 규칙만 정의합니다. `Circle`은 그 동작을 원의 넓이를 계산하는 방식으로 구현합니다.

```kotlin
interface Shape {
    fun area(): Double
}

class Circle(private val radius: Double) : Shape {
    override fun area(): Double {
        return Math.PI * radius * radius
    }
}

fun main() {
    val shape: Shape = Circle(2.0)
    println(shape.area())
}
```

호출하는 쪽은 `Shape`의 구체적인 구현을 알 필요 없이 `area()`를 사용할 수 있습니다.
