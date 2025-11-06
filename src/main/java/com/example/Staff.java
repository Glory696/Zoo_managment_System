package com.example;

// Интерфейс для всего персонала
interface Staff {
    void work();
    void cleanEnclosure(Enclosure enclosure);
    double getSalary();
    String getName();
}

// Абстрактный класс для базовой функциональности персонала
abstract class AbstractStaff implements Staff {
    private String name;
    private String id;
    private double salary;

    public AbstractStaff(String name, String id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    // Геттеры с инкапсуляцией
    public String getName() { return name; }
    public String getId() { return id; }
    public double getSalary() { return salary; }

    // Сеттеры с валидацией
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        }
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "{" +
                "name='" + name + '\'' +
                ", id='" + id + '\'' +
                ", salary=" + salary +
                '}';
    }
}

// Класс Ветеринар
class Veterinarian extends AbstractStaff {
    private String licenseNumber;
    private String specialization;

    public Veterinarian(String name, String id, double salary,
                        String licenseNumber, String specialization) {
        super(name, id, salary);
        this.licenseNumber = licenseNumber;
        this.specialization = specialization;
    }

    // Инкапсуляция - приватные поля с публичными геттерами
    public String getLicenseNumber() { return licenseNumber; }
    public String getSpecialization() { return specialization; }

    // Демонстрация полиморфизма - метод работает с любым Animal
    public void examineAnimal(Animal animal) {
        System.out.println(getName() + " осматривает " +
                ((Vertebrate)animal).getName() +
                " (" + animal.getClass().getSimpleName() + ")");

        // Полиморфный вызов
        animal.makeSound();

        System.out.println("✓ Проверка здоровья завершена");
    }

    public void treatAnimal(Animal animal) {
        System.out.println(getName() + " лечит " +
                ((Vertebrate)animal).getName());
    }

    @Override
    public void work() {
        System.out.println(getName() + " (Ветеринар) проводит осмотр животных");
    }

    @Override
    public void cleanEnclosure(Enclosure enclosure) {
        System.out.println(getName() + " проверяет санитарное состояние вольера '" +
                enclosure.getName() + "'");
    }
}

// Класс Смотритель
class Zookeeper extends AbstractStaff {
    private int experienceYears;
    private String assignedArea;

    public Zookeeper(String name, String id, double salary,
                     int experienceYears, String assignedArea) {
        super(name, id, salary);
        this.experienceYears = experienceYears;
        this.assignedArea = assignedArea;
    }

    public int getExperienceYears() { return experienceYears; }
    public String getAssignedArea() { return assignedArea; }

    // Полиморфное кормление всех животных в вольере
    public void feedAnimalsInEnclosure(Enclosure enclosure) {
        System.out.println("\n" + getName() + " кормит животных в вольере '" +
                enclosure.getName() + "':");

        for (Animal animal : enclosure.getAnimals()) {
            System.out.print("→ " + ((Vertebrate)animal).getName() + ": ");
            // Полиморфный вызов - каждый тип животного ест по-своему
            animal.feed();
        }
    }

    public void monitorAnimals() {
        System.out.println(getName() + " наблюдает за животными в зоне '" +
                assignedArea + "'");
    }

    @Override
    public void work() {
        System.out.println(getName() + " (Смотритель) ухаживает за животными");
    }

    @Override
    public void cleanEnclosure(Enclosure enclosure) {
        System.out.println(getName() + " чистит вольер '" + enclosure.getName() + "'");
        enclosure.displayAnimals();
    }
}