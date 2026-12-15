
fun powitaj(imie: String) {
    println("Czesc, $imie!")
}

fun dodaj(a: Int, b: Int): Int {
    return a + b
}

fun main() {

    powitaj("Kuba")

    val wynik1 = dodaj(10, 20)
    val wynik2 = dodaj(15, 25)

    println("Pierwszy wynik: $wynik1")
    println("Drugi wynik: $wynik2")
}
