# Array

`Array`는 크기가 고정된 순서 있는 데이터 묶음입니다. 요소는 인덱스로 읽고 바꿀 수 있습니다.

## 배열 만들기

```kotlin
fun main() {
    val nums = arrayOf(1, 2, 3, 4, 5)
    val ints: Array<Int> = arrayOf(1, 2, 3, 4, 5)
    val primitiveInts = intArrayOf(1, 2, 3, 4, 5)
}
```

같은 타입을 저장하는 간단한 배열은 `intArrayOf()`가 효율적입니다. 여러 타입을 함께 저장해야 한다면 `arrayOf()`를 사용할 수 있습니다.

```kotlin
val mixed = arrayOf(1, "2", 3.14, true, null)
val ints = intArrayOf(1, 2, 3, 4, 5)
```

## 요소 읽기와 변경

대괄호 연산자는 `.get()`과 `.set()`을 간단히 표현한 문법입니다.

```kotlin
fun main() {
    val nums = arrayOf(1, 2, 3, 4, 5)

    println(nums[0]) // 1
    println(nums.get(0)) // 1

    nums[1] = 10
    println(nums[1]) // 10

    println(nums.size) // 5
    println(nums.indices) // 0..4
    println(2 in nums) // false
}
```

## 생성자와 후행 람다

크기와 초기값을 이용해 배열을 만들 수 있습니다.

```kotlin
fun main() {
    val nums = Array(5) { index -> index + 1 }

    println(nums.joinToString()) // 1, 2, 3, 4, 5

    for (number in nums) {
        println(number)
    }
}
```