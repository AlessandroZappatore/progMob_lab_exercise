/**
 * Represents a user profile with lazy-initialized nickname.
 * @property name The user's name.
 * @property email The user's email address.
 * @property nickname Lazy-initialized optional nickname.
 */
class UserProfile(val name: String, val email : String){
    /**
     * Lazy-initialized nickname property.
     */
    lateinit var nickname: String

    /**
     * Prints profile information with nickname status.
     */
    fun printProfile(){
        print("Name: $name, Email: $email, ")
        if (::nickname.isInitialized)
            print("Nickname: $nickname\n")
        else
            print("Nickname not set yet\n")
    }
}

/**
 * Entry point. Creates a user profile and initializes nickname.
 */
fun main() {
    val userProfile = UserProfile(name = "Michael", email = "mike@email.com")
    userProfile.printProfile()

    userProfile.nickname = "Mike"
    userProfile.printProfile()
}