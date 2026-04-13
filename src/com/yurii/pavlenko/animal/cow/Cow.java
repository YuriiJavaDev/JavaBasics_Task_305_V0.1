package com.yurii.pavlenko.animal.cow;

import com.yurii.pavlenko.animal.Animal;

/**
 * Specialized class representing a farm cow.
 */
public class Cow extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Mooo!");
    }
}