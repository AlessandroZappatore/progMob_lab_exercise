/**
 * Sealed class representing delivery options.
 * Can be either HomeDelivery or PickupPoint.
 */
sealed class Delivery {
    /**
     * Home delivery option.
     * @property address The delivery address.
     * @property estimatedDays Estimated days until delivery.
     */
    class HomeDelivery(val address : String, val estimatedDays : Int) : Delivery()

    /**
     * Pickup point option.
     * @property pickupLocation The location of the pickup point.
     */
    class PickupPoint(val pickupLocation : String) : Delivery()
}

/**
 * Describes delivery details based on delivery type.
 * @param delivery The delivery option to describe.
 */
fun describeDelivery(delivery: Delivery) {
    when (delivery) {
        is Delivery.HomeDelivery -> println("The delivery address is: ${delivery.address}, estimated days: ${delivery.estimatedDays}")
        is Delivery.PickupPoint -> println("The pickup point is: ${delivery.pickupLocation}")
    }
}

/**
 * Entry point. Creates and describes different delivery options.
 */
fun main() {
    val homeDelivery = Delivery.HomeDelivery("123 Main St", 3)
    val pickup = Delivery.PickupPoint("City Center Locker")

    describeDelivery(homeDelivery)
    describeDelivery(pickup)
}
