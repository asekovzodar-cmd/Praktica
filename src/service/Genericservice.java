package service;

import java.util.List;

public  interface Genericservice <T>{
    String add(List<T> list);

    T getById(Long id);

    List<T> getAll();

    List<T> sortByName(int number);

    List<T> filterByGender(int number);

    List<T> clear();

}
