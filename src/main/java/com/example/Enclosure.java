package com.example;
import java.util.ArrayList;
import java.util.List;

class Enclosure {
    private List<Animal> animals;
    private String name;
    private double area;

    public Enclosure(String name, double area) {
        this.name = name;
        this.area = area;
        this.animals = new ArrayList<>();
    }

    public void addAnimal(Animal animal) {
        if (animal != null) {
            animals.add(animal);
            System.out.println("Животное " + ((Vertebrate)animal).getName() +
                    " добавлено в вольер " + name);
        } else {
            throw new IllegalArgumentException("Животное не может быть null");
        }
    }

    public void removeAnimal(Animal animal) {
        if (animals.remove(animal)) {
            System.out.println("Животное " + ((Vertebrate)animal).getName() +
                    " удалено из вольера " + name);
        } else {
            System.out.println("Животное не найдено в вольере " + name);
        }
    }

    public List<Animal> getAnimals() {
        return new ArrayList<>(animals);
    }

    public void displayAnimals() {
        System.out.println("\n=== Вольер '" + name + "' ===");
        if (animals.isEmpty()) {
            System.out.println("Вольер пуст");
        } else {
            for (Animal animal : animals) {
                System.out.println("- " + animal);
            }
        }
    }

    public void makeAllSounds() {
        System.out.println("\n=== Звуки в вольере '" + name + "' ===");
        for (Animal animal : animals) {
            animal.makeSound();
        }
    }

    public void feedAllAnimals() {
        System.out.println("\n=== Кормление в вольере '" + name + "' ===");
        for (Animal animal : animals) {
            animal.feed();
        }
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        if (area > 0) {
            this.area = area;
        }
    }
}