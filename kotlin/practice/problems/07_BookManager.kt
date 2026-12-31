
class Book {
    var name: String
    var stock: Int
    
    constructor() {
        this.name = readln().trim()
        this.stock = readln().trim().toInt()
    }
    fun borrowBook(amount: Int): Int {
        if ( amount <= 0 ) {
            println("\n다시 입력해주세요.")

            return 0
        }
        if ( this.stock >= amount ) {
            println("\n대여 완료")
            this.stock -= amount
        } else {
            println("\n재고가 부족합니다.")
        }
        println("\n남은 재고: ${this.stock}")
        return 0
    }

    fun returnBook(amount: Int): Int {
        if ( amount <= 0 ) {
            println("\n다시 입력해주세요.")
            return 0
        }
        println("\n반납이 완료되었습니다.")

        this.stock += amount
        return 0
    }

    fun showInfo() {
        println("\n제목: ${this.name}")
        println("재고: ${this.stock}\n")
    }
} 

fun main() {
    val book1 = Book()
    
    book1.borrowBook(1)
    book1.borrowBook(2)

    book1.returnBook(1)
    book1.showInfo()
}