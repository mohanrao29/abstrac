abstract class Animal {
    // Abstract method (no body)
    abstract fun makeSound()

    // Concrete method (with body)
    fun eat() {
        println("This animal eats food.")
    }
}
fun test(){

}

// Subclass 1
class Dog : Animal() {
    override fun makeSound() {
        println("Dog says: Woof Woof")
    }
}

// Subclass 2
class Cat : Animal() {
    override fun makeSound() {
        println("Cat says: Meow Meow")
    }
}

// Main function
fun main() {
    val dog = Dog()
    dog.makeSound()  // Output: Dog says: Woof Woof
    dog.eat()        // Output: This animal eats food.

    val cat = Cat()
    cat.makeSound()  // Output: Cat says: Meow Meow
    cat.eat()        // Output: This animal eats food.
}

