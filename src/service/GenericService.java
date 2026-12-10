package service;

import model.Animal;
import model.Person;

import java.util.List;

public interface GenericService <T>{
    String add(List<T> t);
    T getById(Long id);
    String removeByName(String name);
    List<T> getall();
    List<T> sortByName();
    List<T> filterByGender();
    List<T> clear();

    boolean getAll();
}