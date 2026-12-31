
fun main() {

    // listOf() : 읽기 전용 리스트 생성
    val readOnlyShapes = listOf("triangle", "square", "circle")
    println(readOnlyShapes) // [triangle, square, circle]

    // 변경이 가능한 리스트, 자료형을 < > 안에 명시해야 함.
    val shapes: MutableList<String> = mutableListOf("triangle", "square", "circle")
    println(shapes)

    val shapesLocked: List<String> = shapes // List 인터페이스를 사용하여 shapes를 읽기 전용으로 변환
    println(shapesLocked)

    // 리스트 요소에 인덱스 값으로 접근하기
    println(shapes[0]) // triangle
    println(shapes.first())
    println(shapes.last())

    // 리스트 요소의 개수
    println(shapes.size) // 3

    // 요소 확인
    println("test" in shapes)

    // 추가 및 삭제
    shapes.add("test")
    println(shapes) // [triangle, square, circle, test]

    shapes.remove("triangle")
    println(shapes) // [square, circle, test]

    /*
    readOnlyShapes.add("test") // 읽기 전용 리스트는 요소를 추가할 수 없음
    println(readOnlyShapes) // [triangle, square, circle]
    */

}