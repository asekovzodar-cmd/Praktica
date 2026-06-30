import enums.Gender;
import model.Animal;
import model.Person;
import service.AnimalServiceImpl;
import service.impl.Personservice.PersonserviceImpl;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        PersonserviceImpl personService = new PersonserviceImpl();

        List<Person> people = new ArrayList<>();

        people.add(new Person(1L,"Jodar",24,Gender.MALE));
        people.add(new Person(2L,"Nuraiym",20,Gender.FEMALE));
        people.add(new Person(3L,"Kuty",19,Gender.MALE));

        System.out.println(personService.add(people));

        System.out.println(personService.getById(2L));

        System.out.println(personService.getAll());

        System.out.println(personService.sortByName(1));

        System.out.println(personService.filterByGender(2));

        AnimalServiceImpl animalService = new AnimalServiceImpl();

        List<Animal> animals = new ArrayList<>();

        animals.add(new Animal(1L,"Cat",2,Gender.FEMALE));
        animals.add(new Animal(2L,"Dog",3,Gender.MALE));

        animalService.add(animals);

        System.out.println(animalService.getAll());

        System.out.println(animalService.sortByName(2));

        System.out.println(animalService.filterByGender(1));

        animalService.clear();

        System.out.println(animalService.getAll());

        }
    }
