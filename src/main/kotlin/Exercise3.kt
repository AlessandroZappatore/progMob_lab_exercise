/**
 * Represents a product with a name and price.
 * Uses companion object to track total products created.
 * @property name The product name.
 * @property price The product price.
 */
class Product(val name : String, val price : Double){
    companion object {
        /**
         * Counts total products instantiated.
         */
        var totalProduct : Int = 0

        /**
         * Displays the total number of products created.
         */
        fun printTotalProduct() {
            println("Total Product: $totalProduct")
        }
    }
    init {
        totalProduct++
    }
}

/**
 * Entry point. Creates products and displays the total count.
 */
fun main() {
    val product1 = Product("Laptop", 999.99)
    val product2 = Product("Smartphone", 499.99)
    val product3 = Product("Headphones", 199.99)

    Product.printTotalProduct()
}