package service.serviceImpl;
import Gender.Gender;
import db.Database;
import model.Animal;
import model.Person;
import service.GenericService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PersonServiceImpl implements GenericService<Person> {

    private Database database;
    private Scanner scanner = new Scanner(System.in);

    public PersonServiceImpl(Database database){
        this.database = database;
    }
    @Override
    public String add(List <Person> persons) {
        database.getUsers().addAll(persons);
        return "Адамдар ийгиликтуу кошулду!";
    }

    @Override
    public Person getById(Long id) {
        for (Person person: database.getUsers()){
            if (person.getId().equals(id)){
                return person;
            }
        }
        return null;
    }

    @Override
    public String removeByName(String name) {
        for (int i = 0; i < database.getUsers().size(); i++) {
            if (database.getUsers().get(i).getName().equalsIgnoreCase(name)){
                database.getUsers().remove(i);
                return "Адам ийгиликтуу очурулдуу!";
            }
        }
        return "Адам табылган жок!";
    }

    @Override
    public List<Person> getall() {
        return database.getUsers();
    }

    @Override
    public List<Person> sortByName() {
        System.out.println("1. Ascending (Осуу тартиби)");
        System.out.println("2. Descending (Кемуу тартиби)");
        System.out.println("3. Танданыз: ");
        int choice = scanner.nextInt();
        List<Person> sorted = new ArrayList<>(database.getUsers());
        if (choice == 1){
            for (int i = 0; i < sorted.size(); i++) {
                for (int j = i + 1; j < sorted.size(); j++){
                    if (sorted.get(i).getName()
                            .compareToIgnoreCase(sorted.get(j).getName()) > 0){

                        Person temp = sorted.get(i);
                        sorted.set(j, sorted.get(j));
                        sorted.set(j, temp);
                    }
                }
            }
            }else {
            System.out.println("Туура эмес тандоо!");
        }
        return sorted;
    }

    @Override
    public List<Person> filterByGender() {
        System.out.println("1. FEMALE");
        System.out.println("2. MALE");
        System.out.println("Танданыз: ");
        int choice = scanner.nextInt();
        List<Person> filtered = new ArrayList<>();
        Gender gender = null;
        if (choice == 1){
            gender = Gender.FEMALE;
        } else if (choice == 2) {
            gender = Gender.MALE;
        }
        if (gender!= null){
            for (Person person: database.getUsers()){
                if (person.getGender() == gender){
                    filtered.add(person);
                }
            }
        }else {
            System.out.println("Туура эмес тандоо!");
        }
        return filtered;
    }
    @Override
    public List<Person> clear() {
        database.getUsers().clear();
        return database.getUsers();
    }

    @Override
    public boolean getAll() {
        return false;
    }
}
