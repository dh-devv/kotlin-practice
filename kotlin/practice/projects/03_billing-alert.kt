// 고지서 알림 프로그램 
// 글로 이해하기 힘든 개념들을 ai를 통해 주석으로 정리함. 

// [1. 데이터 모델] 고지서 한 장의 정보를 담는 data class
// data class를 쓰면 toString(), equals(), copy() 같은 편의 함수가 자동으로 만들어진다.
data class BillNotice(
    val title: String,          // 고지서 이름 (예: "전기요금")
    val amount: Int,            // 금액
    val dueDate: String,        // 납부 기한
    val isPaid: Boolean = false // 납부 여부 (기본값 false -> 생성 시 생략 가능)
)

// [2. 인터페이스(약속서)] 저장소가 반드시 제공해야 할 기능을 선언한다.
interface BillRepository {
    // 여기서는 "기본 구현"을 넣어 두었음(보통은 `fun getAll(): List<BillNotice>`처럼 본문 없이 비워 두는 게 더 흔함).
    // 실제 FakeBillRepository에서 override로 덮어쓰므로 이 기본 리스트는 실행 시 쓰이지 않는다.
    fun getAll(): List<BillNotice> = listOf(
        BillNotice("test 고지서", 10000, "12:31")
    )
}

// [3. 구현체] `: BillRepository`로 약속을 따르겠다고 선언한 가짜 DB 클래스
class FakeBillRepository : BillRepository {
    // 인터페이스에 있던 getAll()을 실제로 동작하도록 다시 정의(override)한다.
    override fun getAll(): List<BillNotice> {
        // 나중에 Room DB나 API로 바뀌어도 반환 타입(List<BillNotice>)만 맞으면 호출 쪽은 그대로 둔다.
        return listOf(
            BillNotice("전기요금", 10000, "12:31"),
            BillNotice("수도요금", 5000, "01:10")
        )
    }
}

// [4. 진입점] 프로그램이 실제로 시작되는 곳
fun main() {
    // 원본 고지서 1건 생성 (isPaid는 기본값 false)
    val original = BillNotice("test 고지서", 10000, "12:31")

    // original을 직접 고치지 않고, isPaid만 true로 바꾼 '새 객체'를 복사 생성
    val paidNotice = original.copy(isPaid = true)

    println(original)   // 원본 출력 (isPaid=false 유지)
    println(paidNotice) // 복사본 출력 (isPaid=true)

    // amount만 12000으로 바꾼 새 객체 생성
    val updatedNotice = original.copy(amount = 12000)

    // data class는 참조가 아니라 '값'으로 비교하므로 금액이 다르면 false가 나온다.
    println(updatedNotice == original)

    // 변수의 타입은 인터페이스(BillRepository), 실제 객체는 구현체(FakeBillRepository)
    val repo: BillRepository = FakeBillRepository()

    // 목록을 가져온 뒤(getAll()), 요소를 하나씩 꺼내(forEach) 출력(it = 각 BillNotice)
    repo.getAll().forEach { println(it) }
}