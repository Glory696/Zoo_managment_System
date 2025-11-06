package com.example;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== СИСТЕМА УПРАВЛЕНИЯ ЗООПАРКОМ ===\n");

        // Создание животных
        Lion simba = new Lion("Симба", 5, 190.5, "золотистый");
        Elephant dumbo = new Elephant("Дамбо", 10, 4500.0, 1.2);
        Snake kaa = new Snake("Каа", 3, 15.5, 25.0, 4.2, false);

        // Создание вольеров
        Enclosure savannaEnclosure = new Enclosure("Саванна", 500.0);
        Enclosure reptileEnclosure = new Enclosure("Террариум", 50.0);

        // Добавление животных в вольеры
        savannaEnclosure.addAnimal(simba);
        savannaEnclosure.addAnimal(dumbo);
        reptileEnclosure.addAnimal(kaa);

        // СОЗДАНИЕ ПЕРСОНАЛА
        Veterinarian drSmith = new Veterinarian("Доктор Смит", "VET001", 75000,
                "MED12345", "Хирургия");
        Zookeeper john = new Zookeeper("Джон", "ZK001", 45000, 5, "Саванна");
        Zookeeper sarah = new Zookeeper("Сара", "ZK002", 42000, 3, "Террариум");

        System.out.println("\n=== РАБОТА ПЕРСОНАЛА ===");

        // Демонстрация инкапсуляции - доступ только через геттеры
        System.out.println("\n--- Информация о персонале ---");
        System.out.println("Ветеринар: " + drSmith.getName() +
                ", Лицензия: " + drSmith.getLicenseNumber() +
                ", Зарплата: " + drSmith.getSalary());
        System.out.println("Смотритель: " + john.getName() +
                ", Опыт: " + john.getExperienceYears() + " лет");

        // Демонстрация полиморфизма через интерфейс Staff
        System.out.println("\n--- Работа всего персонала (полиморфизм) ---");
        Staff[] staffMembers = {drSmith, john, sarah};

        for (Staff staff : staffMembers) {
            staff.work(); // Полиморфный вызов
        }

        System.out.println("\n--- Специфические обязанности ---");

        // Ветеринар осматривает животных (полиморфизм с Animal)
        System.out.println("\n● Осмотр животных ветеринаром:");
        drSmith.examineAnimal(simba);
        drSmith.examineAnimal(kaa);

        // Смотрители кормят животных (полиморфизм с Animal)
        System.out.println("\n● Кормление животных смотрителями:");
        john.feedAnimalsInEnclosure(savannaEnclosure);
        sarah.feedAnimalsInEnclosure(reptileEnclosure);

        // Уборка вольеров
        System.out.println("\n● Уборка вольеров:");
        for (Staff staff : staffMembers) {
            staff.cleanEnclosure(savannaEnclosure);
        }

        // Демонстрация работы с коллекцией сотрудников
        System.out.println("\n=== УПРАВЛЕНИЕ ПЕРСОНАЛОМ ===");
        manageStaff(staffMembers, savannaEnclosure);
    }

    // Метод демонстрирующий полиморфное использование персонала
    public static void manageStaff(Staff[] staff, Enclosure enclosure) {
        System.out.println("\n--- Управление задачами персонала ---");

        for (Staff employee : staff) {
            System.out.println("\nЗадачи для " + employee.getName() + ":");
            employee.work();

            if (employee instanceof Zookeeper) {
                ((Zookeeper) employee).feedAnimalsInEnclosure(enclosure);
            } else if (employee instanceof Veterinarian) {
                // Ветеринар может осмотреть случайное животное из вольера
                if (!enclosure.getAnimals().isEmpty()) {
                    Animal randomAnimal = enclosure.getAnimals().get(0);
                    ((Veterinarian) employee).examineAnimal(randomAnimal);
                }
            }
        }
    }
}