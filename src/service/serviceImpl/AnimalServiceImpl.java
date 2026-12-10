package service.serviceImpl;

import Gender.Gender;
import db.Database;
import model.Animal;
import service.GenericService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import static java.util.stream.Collectors.toList;

public class AnimalServiceImpl implements GenericService<Animal> {
    private Database database;
    private Scanner  scanner = new Scanner(System.in);

    public AnimalServiceImpl(Database database) {
        this.database = database;
    }

    @Override
    public String add(List<Animal> animals) {
        database.getAnimals().addAll(animals);
        return "Жаныбарлар ийгиликтуу кошулду!";
    }

    @Override
    public Animal getById(Long id) {
        return database.getAnimals()
                .stream()
                .filter(animal -> animal.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public String removeByName(String name) {
        for (int i = 0; i < database.getAnimals().size(); i++) {
            if (database.getAnimals().get(i).getName()
                    .equalsIgnoreCase(name)) {

                database.getAnimals().remove(i);
                return "Жаныбар ийгиликтуу очурулду!";
            }
        }
        return "Мындай жаныбар табылган жок!";
    }

    @Override
    public List<Animal> getall() {
        return database.getAnimals();
    }

    @Override
    public List<Animal> sortByName() {
        System.out.println("1. Ascending");
        System.out.println("2. Descending");
        System.out.print("Танданыз : ");

        int choice = scanner.nextInt();

        if (choice == 1) {
            return database.getAnimals()
                    .stream()
                    .sorted(Comparator.comparing(
                            Animal::getName,
                            String.CASE_INSENSITIVE_ORDER))
                    .collect(toList());

        } else if (choice == 2) {
            return database.getAnimals()
                    .stream()
                    .sorted(Comparator.comparing(
                            Animal::getName,
                            String.CASE_INSENSITIVE_ORDER).reversed())
                    .collect(toList());
        }

        System.out.println("Туура эмес тандоо!");
        return new ArrayList<>();
    }

    @Override
    public List<Animal> filterByGender() {
        System.out.println("1. FEMALE");
        System.out.println("2. MALE");
        System.out.print("Танданыз: ");

        int choice = scanner.nextInt();

        Gender gender = null;

        if (choice == 1) {
            gender = Gender.FEMALE;
        } else if (choice == 2) {
            gender = Gender.MALE;
        }

        if (gender == null) {
            System.out.println("Туура эмес тандоо!");
            return new ArrayList<>();
        }

        Gender finalGender = gender;

        return database.getAnimals()
                .stream()
                .filter(animal -> animal.getGender() == finalGender)
                .collect(toList());
    }

    @Override
    public List<Animal> clear() {
        database.getAnimals().clear();
        return database.getAnimals();
    }

    @Override
    public boolean getAll() {
        return false;
    }
}
