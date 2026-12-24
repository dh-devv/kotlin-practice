# 컬렉션 ( collection )
- 여러 개의 데이터를 하나의 그룹으로 묶어 관리하는 자료 구조이다.

## 종류
- Array ( 이 파일에서 설명하는 파트 )
- List
- Set
- Map
- Sequence

---

# Array ( 배열 )
- 데이터가 정확히 고정된 개수로 정해져 있다. ( 크기를 바꿀 수 없다. )

```kotlin
fun main() {
    val nums = arrayOf(1, 2, 3, 4, 5) // arrayOf() 를 사용하여 배열 선언하기

    val nums2: Array<Int> = arrayOf(1, 2, 3, 4, 5) // Array() 를 사용하여 배열 선언하기
    val nums3 = intArrayOf(1, 2, 3, 4, 5)
}
```

- intArrayOf() 함수는 Int 값을 저장하는 배열 ( 민감, 정수 데이터 )
- arrayOf() 는 다양한 타입으로의 변환이 필요한 경우 또는 다양한 타입을 저장하는 경우에 사용한다.

```kotlin
fun main() {
    val nums1 = arrayOf(1, "2", 3.14, true, null) // 다양한 자료형
    val nums2 = intArrayOf(1, 2, 3, 4, 5)   // 정수형
}
```

## trailing lambda ( 트에일링 람다 )

```kotlin
fun main() {
    val nums = Array(5) { i -> i + 1 }  // 마지막 인자 괄호가 빠짐
    println(nums.joinToString())  // 1, 2, 3, 4, 5

    val numbers = Array(5) { index -> index }
    for ( number in numbers ) {
        println("num = ${number})
    }
}
```

### subscript operation ( 첨자 연산 )
- 인덱스나 키 값을 통해 요소에 접근, 값을 할당하는 연산을 의미한다.

- syntactic sugar :  [ ] ( 대괄호 ) 를 사용한 표현 ( nums[0] == nums.get(0) )

```kotlin
fun main() {
    val nums = arrayOf(1, 2, 3, 4, 5)
    println(nums[0])

    nums[1] = 10
    println(nums[1])
    println(nums.size()) // 5
    println(nums.indices) // 0..4
    println(2 in nums) // false
}
```