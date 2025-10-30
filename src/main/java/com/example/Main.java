package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== СИСТЕМА УПРАВЛЕНИЯ ЗООПАРКОМ ===\n");


        Lion simba = new Lion("Симба", 5, 190.5, "золотистый");
        Elephant dumbo = new Elephant("Дамбо", 10, 4500.0, 1.2);
        Snake kaa = new Snake("Каа", 3, 15.5, 25.0, 4.2, false);


        Enclosure savannaEnclosure = new Enclosure("Саванна", 500.0);
        Enclosure reptileEnclosure = new Enclosure("Террариум", 50.0);


        savannaEnclosure.addAnimal(simba);
        savannaEnclosure.addAnimal(dumbo);
        reptileEnclosure.addAnimal(kaa);


        savannaEnclosure.displayAnimals();
        reptileEnclosure.displayAnimals();


        System.out.println("\n=== ДЕМОНСТРАЦИЯ ПОЛИМОРФИЗМА ===");


        Animal[] animals = {simba, dumbo, kaa};


        System.out.println("\n--- Все животные издают звуки (полиморфизм) ---");
        for (Animal animal : animals) {
            animal.makeSound();
        }

        System.out.println("\n--- Все животные едят (полиморфизм) ---");
        for (Animal animal : animals) {
            animal.feed();
        }


        savannaEnclosure.makeAllSounds();
        savannaEnclosure.feedAllAnimals();


        System.out.println("\n=== СПЕЦИФИЧЕСКИЕ МЕТОДЫ ===");
        simba.hunt();
        dumbo.sprayWater();
        kaa.baskInSun();
        kaa.shedSkin();


        System.out.println("\n=== ДЕМОНСТРАЦИЯ ИНКАПСУЛЯЦИИ ===");
        System.out.println("Возраст Симы: " + simba.getAge() + " лет");
        simba.setAge(6); // Используем сеттер с проверкой
        System.out.println("Новый возраст Симы: " + simba.getAge() + " лет");


        try {
            simba.setAge(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }


        System.out.println("\n=== УПРАВЛЕНИЕ ВОЛЬЕРАМИ ===");
        reptileEnclosure.displayAnimals();
        reptileEnclosure.removeAnimal(kaa);
        reptileEnclosure.displayAnimals();


        System.out.println("\n=== ДЕМОНСТРАЦИЯ НАСЛЕДОВАНИЯ ===");
        System.out.println("Все животные могут спать и двигаться:");
        for (Animal animal : animals) {
            ((Vertebrate) animal).sleep();
            ((Vertebrate) animal).move();
        }
    }
}