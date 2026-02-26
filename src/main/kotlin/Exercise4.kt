/**
 * Data class representing a product.
 * @property name The product name.
 * @property price The product price in euros.
 */
data class ProductDC(val name: String, val price: Double)

/**
 * Data class representing an order.
 * @property orderId Unique order identifier.
 * @property product The product in the order.
 * @property quantity Number of items ordered.
 */
data class OrderDC(val orderId: Int, val product: ProductDC, val quantity: Int)

/**
 * Entry point. Creates products and orders, displaying order details.
 */
fun main() {
    val laptop = ProductDC("Laptop", 999.99)
    val phone = ProductDC("Phone", 499.99)

    val order1 = OrderDC(101, laptop, 2)
    val order2 = OrderDC(102, phone, 3)

    println("Order ID: ${order1.orderId}, Product: ${order1.product.name} (${order1.product.price} Eur), Quantity: ${order1.quantity}, Total: ${order1.product.price * order1.quantity} Eur")
    println("Order ID: ${order2.orderId}, Product: ${order2.product.name} (${order2.product.price} Eur), Quantity: ${order2.quantity}, Total: ${order2.product.price * order2.quantity} Eur")
}
