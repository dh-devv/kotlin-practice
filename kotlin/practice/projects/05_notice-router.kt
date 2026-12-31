
data class NoticeItem(
    val id: Int, val title: String,
    val category: String, val isUrgent: Boolean,
    val memo: String?)

class NoticeRouter {
    private val notices = mutableListOf<NoticeItem>()
    val allNotices: List<NoticeItem>
        get() = notices.toList()

    fun addNotice(item: NoticeItem) {
        notices.add(item)
    }

    fun routeByCategory(category: String): List<NoticeItem> {
        val matched = mutableListOf<NoticeItem>()

        for (notice in allNotices) {
            if ( notice.category == category) {
                matched.add(notice)
            }
        }
        return matched
    }

    fun routeUrgent(): List<NoticeItem> {
        val matched = mutableListOf<NoticeItem>()

        for (notice in allNotices) {
            if ( notice.isUrgent == true )
                matched.add(notice)
        }
        return matched
    }

    fun printNotices(items: List<NoticeItem>) {
        items.forEach { item ->

            if (item.isUrgent == true) println("[긴급]") else println("")
            println("${item.title} : ${item.category}")

            if (item.memo != null ) println(item.memo)
            else println("메모가 없습니다.")

        }
    }

}

fun main() {
    val router = NoticeRouter()
    val sampleNotices = NoticeItem(1, "test", "practice", false, null)
    val sampleNotices2 = NoticeItem(2, "test2", "test", true, "집 가고 싶다.")

    router.addNotice(sampleNotices)
    router.addNotice(sampleNotices2)

    val testList = router.routeByCategory("practice")
    println(testList)

    val urgentList = router.routeUrgent()
    println(urgentList)

    router.printNotices(testList)
    router.printNotices(urgentList)
}
