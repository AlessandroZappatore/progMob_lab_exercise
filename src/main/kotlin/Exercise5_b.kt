/**
 * Represents an employee with lazy-initialized department.
 * @property name The employee's name.
 * @property id The employee's unique identifier.
 * @property department Lazy-initialized department assignment.
 */
class Employee(val name : String, val id : Int) {
    /**
     * Lazy-initialized department property.
     */
    lateinit var department : String

    /**
     * Assigns a department to the employee.
     * @param dept The department name to assign.
     */
    fun assignDepartment(dept : String){
        this.department = dept
    }

    /**
     * Prints employee details with department status.
     */
    fun printEmployeeDetails(){
        print("Name: $name, ID: $id, ")
        if (::department.isInitialized)
            print("Department: $department\n")
        else
            print("Department not assigned yet\n")
    }
}

/**
 * Entry point. Creates an employee and assigns a department.
 */
fun main() {
    val employee = Employee(name = "Alice", id = 12345)
    employee.printEmployeeDetails()

    // employee.assignDepartment("Engineering")
    employee.department = "Engineering"
    employee.printEmployeeDetails()
}