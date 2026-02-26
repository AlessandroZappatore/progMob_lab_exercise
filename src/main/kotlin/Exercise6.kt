/**
 * Generates a random number using lazy initialization.
 */
class NumberGenerator {
    /**
     * Lazy-initialized random number between 1 and 100.
     * Computed only on first access.
     */
    val randomNumber : Int by lazy {
        println("Computing the number ... ")
        (1..100).random()
    }

    /**
     * Prints the generated random number.
     */
    fun printNumber() {
        println("The generated number is: $randomNumber")
    }
}

/**
 * Entry point. Creates a generator and prints the number twice.
 */
fun main() {
    val generator = NumberGenerator()
    generator.printNumber()
    generator.printNumber()
}