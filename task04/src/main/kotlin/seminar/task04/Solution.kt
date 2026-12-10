package seminar.task04

data class CartLine(val name: String, val unitPrice: Int, val quantity: Int)
data class Receipt(val totalItems: Int, val totalCost: Long)

fun receipt(lines: List<CartLine>): Receipt {
    val ir = Receipt(0,0L)
    return lines.fold(ir){acc, line -> Receipt(acc.totalItems+line.quantity, (acc.totalCost+(line.unitPrice.toLong()*line.quantity))) }
}
