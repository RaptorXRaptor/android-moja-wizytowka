
fun obliczKoszt(cena: Double, ilosc: Int): Double {
    return cena * ilosc
}

fun main() {

    val zeszyty = obliczKoszt(4.50, 3)
    val dlugopisy = obliczKoszt(2.00, 5)

    val suma = zeszyty + dlugopisy

    println("Koszt zeszytow: $zeszyty zl")
    println("Koszt dlugopisow: $dlugopisy zl")
    println("Calkowity koszt: $suma zl")
}
