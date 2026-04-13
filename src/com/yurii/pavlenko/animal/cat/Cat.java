package com.yurii.pavlenko.animal.cat;

import com.yurii.pavlenko.animal.Animal;

/**
 * Specialized class representing a farm cat.
 */
public class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }
}