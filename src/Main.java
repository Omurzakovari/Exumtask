import Gender.Gender;
import db.Database;
import model.Animal;
import model.Person;
import service.serviceImpl.AnimalServiceImpl;
import service.serviceImpl.PersonServiceImpl;

import java.util.Arrays;
import java.util.List;

public class Main{
    public  static void main(String[] args) {
        Database database = new Database();

        PersonServiceImpl personService =
                new PersonServiceImpl(database);

        AnimalServiceImpl animalService =
                new AnimalServiceImpl(database);

        List<Person> persons = Arrays.asList(
                new Person(1L, "Aibek", 22, Gender.MALE),
                new Person(2L, "Aigerim", 20, Gender.FEMALE),
                new Person(3L, "Bekzat", 25, Gender.MALE),
                new Person(4L, "Meerim", 21, Gender.FEMALE)
        );

        List<Animal> animals = Arrays.asList(
                new Animal(1L, "Арстан", 5, Gender.MALE),
                new Animal(2L, "Мышык", 3, Gender.FEMALE),
                new Animal(3L, "Ит", 4, Gender.MALE),
                new Animal(4L, "Коен", 2, Gender.FEMALE)
        );

        // Person

        System.out.println("========== PERSON ==========");

        System.out.println(personService.add(persons));

        System.out.println("\nGet By Id:");
        System.out.println(personService.getById(1L));

        System.out.println("\nGet All:");
        System.out.println(personService.getAll());

        System.out.println("\nSort By Name:");
        System.out.println(personService.sortByName());

        System.out.println("\nFilter By Gender:");
        System.out.println(personService.filterByGender());

        System.out.println("\nRemove By Name:");
        System.out.println(personService.removeByName("Aibek"));

        System.out.println("\nAfter Remove:");
        System.out.println(personService.getAll());

                //Animal
        System.out.println("\n========== ANIMAL ==========");

        System.out.println(animalService.add(animals));

        System.out.println("\nGet By Id:");
        System.out.println(animalService.getById(2L));

        System.out.println("\nGet All:");
        System.out.println(animalService.getAll());

        System.out.println("\nSort By Name:");
        System.out.println(animalService.sortByName());

        System.out.println("\nFilter By Gender:");
        System.out.println(animalService.filterByGender());

        System.out.println("\nRemove By Name:");
        System.out.println(animalService.removeByName("Арыстан"));

        System.out.println("\nAfter Remove:");
        System.out.println(animalService.getAll());

        System.out.println("\nClear Persons:");
        System.out.println(personService.clear());

        System.out.println("\nClear Animals:");
        System.out.println(animalService.clear());
    }
}
