# Virtual Farm: Polymorphic Iteration (JavaBasics_Task_305_V0.1)

## 📖 Description
In large-scale systems, we often need to process collections of different objects that share a common behavior. This project demonstrates **Polymorphic Iteration** using a virtual farm scenario. By storing `Cat` and `Cow` objects in an `Animal[]` array, we can treat the entire "pen" as a single collection of animals. During iteration, Java's dynamic binding mechanism ensures that the correct `makeSound()` implementation is triggered for each specific species. This approach allows the system to scale easily—new animals can be added to the farm without changing the core iteration logic.

## 📋 Requirements Compliance
- **Subclass Diversity**: Implemented `Cat` and `Cow` classes with specialized behaviors.
- **Polymorphic Collection**: Used an array of the base type `Animal` to store varied subclasses.
- **Iteration Logic**: Employed an `for-each` loop to process the array elements.
- **Dynamic Binding**: Verified that runtime method resolution produces "Meow!" and "Mooo!" respectively.
- **Professional Packaging**: Organized code into `animal` (with sub-packages) and `app` modules.

## 🚀 Architectural Stack
- Java 8+ (Inheritance, Polymorphism, Arrays, For-each loop)

## 🏗️ Implementation Details
- **Animal**: The base type for all farm inhabitants.
- **Cat**: A specific animal providing the "Meow!" implementation.
- **Cow**: A specific animal providing the "Mooo!" implementation.
- **FarmLauncherApp**: The execution entry point managing the farm "pen".

## 📋 Expected result
```text
Meow!
Mooo!
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_305/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── FarmLauncherApp.java
    │                 └── animal/
    │                     ├── cat/
    │                     │   └── Cat.java
    │                     ├── cow/
    │                     │   └── Cow.java
    │                     └── Animal.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.animal.Animal;
import com.yurii.pavlenko.animal.cat.Cat;
import com.yurii.pavlenko.animal.cow.Cow;

public class FarmLauncherApp {

    public static void main(String[] args) {

        Animal[] pen = { new Cat(), new Cow() };

        for (Animal animal : pen) {
            animal.makeSound();
        }
    }
}
```
```java
package com.yurii.pavlenko.animal;

public class Animal {
    public void makeSound() {
        System.out.println("Some sound...");
    }
}
```
```java
package com.yurii.pavlenko.animal.cat;

import com.yurii.pavlenko.animal.Animal;

public class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
