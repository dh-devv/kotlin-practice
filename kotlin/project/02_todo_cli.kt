
// todos를 글로벌 변수로 둬서 매개변수 없이 접근할 수 있도록 함.
val todos: MutableMap<String, String> = mutableMapOf()    // 일정을 저장할 변수 ( 이름 : 날짜 )

fun edit() {
    print("수정할 일정을 입력하세요: ")
    val name = readln().trim()

    print("변경된 일정을 입력하세요: ")
    val reName = readln().trim()

    print("변경된 날짜를 입력하세요: ")
    val date = readln().trim()

    if ( name in todos ) {
        if ( name == reName ) {
            todos[name] = date
        }
        else {
        todos[reName] = date
        todos.remove(name)
        }

        println("변경이 완료되었습니다.\n")

    } else {
        println("존재하지 않는 일정입니다.\n")
    }

}

fun status() {
    for ( (name, date) in todos ) {
        println("${name} : ${date} ")
    }
}

fun add() {
    print("일정을 입력하세요: ")
    val name = readln().trim()

    print("날짜를 입력하세요: ")
    val date = readln().trim()

    todos[name] = date
    println("저장이 완료되었습니다.\n")
}

fun main() {
    println("메뉴 번호 (1: 추가, 2: 목록, 3: 수정, 4: 종료 )")
    println("영어만 사용하세요.")

    var loopValue = true

    while (loopValue) {
        
        print("\n숫자를 입력하세요: ")
        val menu = readln().toInt() // User의 입력

    

        val input = when(menu) {

            1 -> add()
            2 -> status()
            3 -> edit()
            4 -> loopValue = false

            else -> print("잘못된 입력입니다.\n")
        }
    }

    println("프로그램이 종료되었습니다.")
}