package com.yurii.pavlenko.app;

import com.yurii.pavlenko.animal.Animal;
import com.yurii.pavlenko.animal.cat.Cat;
import com.yurii.pavlenko.animal.cow.Cow;

/**
 * Entry point for simulating a farm choir using polymorphic iteration.
 */
public class FarmLauncherApp {

    public static void main(String[] args) {
        // Polymorphic array: stores different subclasses as their common superclass type
        Animal[] pen = { new Cat(), new Cow() };

        // Process each animal uniformly
        for (Animal animal : pen) {
            // Dynamic binding determines which method to run at runtime
            animal.makeSound();
        }
    }
}