fun main(args: Array<String>) {
    // Membuat array dengan ukuran 5
    val asc = Array(5) { i ->
        (i * i).toString()
    }

    // Menampilkan isi array
    asc.forEach { println(it) }
}