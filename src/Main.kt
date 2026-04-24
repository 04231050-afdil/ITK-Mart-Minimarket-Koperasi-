class Barang(
    private val nama: String,
    private val harga: Int,
    private var stok: Int
) {
    fun getNama() = nama
    fun getHarga() = harga
    fun getStok() = stok

    fun kurangiStok() {
        if (stok > 0) stok--
    }
}

class Pembeli(
    private val nama: String,
    private var saldo: Int
) {
    private var poin: Int = 0

    fun getNama() = nama
    fun getSaldo() = saldo
    fun getPoin() = poin

    fun kurangiSaldo(jumlah: Int) {
        saldo -= jumlah
    }

    fun tambahPoin() {
        poin += 10
    }
}

object Transaksi {
    fun proses(pembeli: Pembeli, barang: Barang) {

        println("\n${pembeli.getNama()} mencoba membeli ${barang.getNama()}")

        if (pembeli.getSaldo() < barang.getHarga()) {
            println("❌ Transaksi gagal: saldo tidak cukup")
        } else if (barang.getStok() <= 0) {
            println("❌ Transaksi gagal: stok habis")
        } else {
            pembeli.kurangiSaldo(barang.getHarga())
            barang.kurangiStok()
            pembeli.tambahPoin()

            println("✅ Transaksi berhasil!")
            println("Sisa saldo: ${pembeli.getSaldo()}")
            println("Sisa stok: ${barang.getStok()}")
            println("Poin pembeli: ${pembeli.getPoin()}")
        }
    }
}

fun main() {

    val indomie = Barang("Indomie", 3000, 1)

    val p1 = Pembeli("Afdil", 2000)
    Transaksi.proses(p1, indomie)

    val p2 = Pembeli("Budi", 10000)
    Transaksi.proses(p2, indomie)

    val p3 = Pembeli("Citra", 10000)
    Transaksi.proses(p3, indomie)
}