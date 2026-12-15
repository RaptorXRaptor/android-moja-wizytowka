
fun birthdayGreeting(name: String = "Rover", age: Int): String {
    val nameGreeting = "Happy Birthday, $name!"
    val ageGreeting = "You are now $age years old!"

    return "$nameGreeting\n$ageGreeting"
}

fun main() {

    println("=== Zadanie 1 ===")
    println(birthdayGreeting("Rover", 5))

    
    println()
    println("=== Zadanie 2 ===")
    println(birthdayGreeting("Rex", 2))

    println()
    println("=== Zadanie 3 ===")
    println(birthdayGreeting(name = "Rex", age = 2))

    println()
    println("=== Zadanie 4 ===")
    println(birthdayGreeting(age = 2, name = "Rex"))

    println()
    println("=== Zadanie 5 ===")
    println(birthdayGreeting(age = 5))
    println(birthdayGreeting(age = 2))
}
