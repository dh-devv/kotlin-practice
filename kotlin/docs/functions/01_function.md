# function
- 특정 작업을 수행하는 코드 블록이다.

- `fun` 키워드를 사용하여 선언한다.

## 구조
- fun 함수명 (인수 1: 타입, 인수 2: 타입): 반환 타입 {
    ...
}

## 예시
```kotlin
fun add(num1: Int, num2: Int): Int {
    return num1 + num2
}

fun hello(name: String): Unit {     // return 값이 없는 함수 ( Unit 은 생략이 가능하다.)
    println("hello ${name}")
}
```