/**
 * Base class representing a vehicle.
 * @property brand The brand of the vehicle.
 * @property year The year of manufacture, nullable.
 */
open class  Vehicle(val brand : String, val year: Int?){
    /**
     * Displays the vehicle's basic information.
     */
    fun displayInfo() {
        print("Brand: $brand, Year: ${year ?: "Unknown"}")
    }
}

/**
 * Represents a car, extending Vehicle.
 * @property fuelType The type of fuel used.
 * @property owner The car owner, nullable.
 */
class Car(brand : String, year : Int?, val fuelType : String, val owner : String?) : Vehicle(brand, year){
    /**
     * Displays complete car information including fuel type and owner.
     */
    fun displayCarInfo() {
        displayInfo()
        println(", Fuel Type: $fuelType, Owner: ${owner ?: "Unknown"}")
    }
}

/**
 * Entry point. Creates and displays car information for demonstration.
 */
fun main() {
    val car1 = Car(brand = "Toyota", year = 2021, fuelType = "Hybrid", owner = "Peter")
    val car2 = Car(brand = "Honda", year = null, fuelType = "Gasoline", owner = null)

    println("Car 1:")
    car1.displayCarInfo()
    println("Car 2:")
    car2.displayCarInfo()
}