
fun obliczGodziny(godzinyTygodniowo: Int, liczbaTygodni: Int): Int {
    return godzinyTygodniowo * liczbaTygodni
}
val imie = "Kajetan"
var klasa = "5TA"
val kierunek = "Technik informatyk"

println("=== DANE UCZNIA ===")
println("Imie: $imie")
println("Klasa: $klasa")
println("Kierunek: $kierunek")

val wynik1 = obliczGodziny(30, 4)
val wynik2 = obliczGodziny(35, 5)

println("")
println("=== LICZBA GODZIN ZAJEC ===")
println("30 godzin tygodniowo przez 4 tygodnie: $wynik1")
println("35 godzin tygodniowo przez 5 tygodni: $wynik2")
