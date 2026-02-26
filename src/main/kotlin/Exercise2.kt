/**
 * Represents a user with basic information.
 * @property name The user's full name.
 * @property nickname Optional nickname.
 * @property age Optional age.
 * @property email The user's email address.
 */
class User (val name : String, val nickname : String?, var age : Int?, var email : String){
    /**
     * Prints all user information to console.
     */
    fun printUserInfo() {
        print("Name: $name, ")

        nickname?.let { nickname ->
            print("Nickname: $nickname, ")
        }?: print("No nickname provided, ")

        print("Age: ${age?: "No age provided"}, ")
        print("Email: $email \n")
    }
}

/**
 * Entry point. Creates and displays user information.
 */
fun main() {
    val user1 = User("John Smith", "Johnny", 30, "john.smith@gmail.com")
    val user2 = User("Jane Doe", null, null, "jane.doe@outlook.com")

    user1.printUserInfo()
    user2.printUserInfo()
}