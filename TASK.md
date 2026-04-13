### Your zoo is expanding, and now you're in charge of a virtual farm where animals all have their own distinct sounds, but they all need to be "asked" to make sounds in the same way.

#### - Start with the familiar Animal base class, with a void makeSound() method that outputs "Some sound...". This will be the basis for all the inhabitants of your farm.

#### - Now add new residents: a graceful cat (Cat) and a majestic cow (Cow). Both of these classes should inherit from Animal. Have Cat override makeSound() to output a gentle "Meow!" and Cow a drawn-out "Mooo!"

#### - In the main method, imagine gathering all your animals into a single "pen." To do this, create an array that can store Animal objects. Add one Cat and one Cow object to this array. Now your task is to loop through this "pen" and ask each animal to "make its sound" by calling makeSound() on each element of the array. Your program should create a veritable farm choir, displaying first "Meow!" and then "Mooo!".

```java
public class Solution {
    public static void main(String[] args) {
        // An array of type Animal stores references to different specific animals.
        Animal[] pen = { new Cat(), new Cow() };

        // Polymorphism: the specific object's version of makeSound() is called,
        // even if the variable is of the Animal base class type.
        for (Animal animal : pen) {
            animal.makeSound(); // Expected output: "Meow!" then "Mooo!"
        }
    }
}
```
