
fun main() {

    // map : key-value 쌍으로 저장된 자료구조

    // mapOf() : 읽기 전용 map 생성
    val readOnlyMap = mapOf("apple" to 100, "kiwi" to 190)
    println(readOnlyMap) // {apple=100, kiwi=190}


    val map: MutableMap<String, Int> = mutableMapOf("apple" to 100, "kiwi" to 190) // 읽기 전용 map을 변경 가능한 map으로 변환
    println(map) // {apple=100, kiwi=190}

    val mapLocked: Map<String, Int> = map // 읽기 전용으로 만들기

    println(map["apple"])
    println(map["banana"]) // null

    map["banana"] = 200 // 요소 추가
    println(map) // {apple=100, kiwi=190, banana=200}

    map.remove("kiwi") // 요소 삭제
    println(map) // {apple=100, banana=200}

    println(map.count()) // 2

    // .containsKey() : key 존재 여부 확인
    // .keys : key 값만 가져오기
    // .values : value 값만 가져오기
}