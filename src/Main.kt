class Barang(
    private val nama: String,
    private val harga: Int,
    private var stok: Int
) {
    fun getNama() = nama
    fun getHarga() = harga
    fun getStok() = stok
}

class Pembeli(
    private val nama: String,
    private var saldo: Int
) {
    private var poin: Int = 0

    fun getNama() = nama
    fun getSaldo() = saldo
    fun getPoin() = poin
}

fun main() {
    println("Program ITK-Mart dimulai")
}