# Sequence

`Sequence`는 요소를 하나씩 필요할 때 계산하는 컬렉션입니다. `map`이나 `filter`를 선언하는 순간에는 계산하지 않고, 결과가 필요한 시점에 처리합니다.

## List와 비교

`List`의 연산은 각 단계에서 중간 컬렉션을 만듭니다. 아래 코드는 먼저 모든 값을 제곱한 뒤, 그 결과를 필터링합니다.

```kotlin
fun main() {
    val result = listOf(1, 2, 3, 4, 5)
        .map { it * it }
        .filter { it > 10 }

    println(result) // [16, 25]
}
```

## 지연 계산하기

`asSequence()`를 사용하면 `map`과 `filter`는 결과를 요청할 때까지 실행되지 않습니다. `toList()` 같은 최종 연산이 호출되면 요소를 하나씩 처리합니다.

```kotlin
fun main() {
    val result = listOf(1, 2, 3, 4, 5)
        .asSequence()
        .map {
            println("제곱: $it")
            it * it
        }
        .filter {
            println("확인: $it")
            it > 10
        }
        .toList()

    println(result) // [16, 25]
}
```

이 경우 첫 번째 값부터 `map`과 `filter`를 거친 뒤 다음 값으로 넘어갑니다. 조건에 맞는 값을 찾으면 `first()`처럼 필요한 결과만 요청해 나머지 요소의 계산을 피할 수도 있습니다.

## 언제 사용할까요?

- 큰 데이터에 여러 변환·필터 연산을 이어서 적용할 때 유용합니다.
- 작은 컬렉션에서는 일반 `List`가 더 간단하고 충분한 경우가 많습니다.
- Sequence는 지연 계산이므로, 결과를 실제로 사용하기 전에는 연산이 실행되지 않습니다.
