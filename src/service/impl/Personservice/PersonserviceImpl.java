package service.impl.Personservice;

import enums.Gender;
import model.Person;
import service.Genericservice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PersonserviceImpl implements Genericservice<Person> {
    List<Person> people = new ArrayList<>();
        @Override
        public String add(List<Person> list) {
            people.addAll(list);
            return "Successfully added!";
        }

        @Override
        public Person getById(Long id) {
            for (Person person : people) {
                if (person.getId()==id) {
                    return person;
                }
            }
            return null;
        }

        @Override
        public List<Person> getAll() {
            return people;
        }

        @Override
        public List<Person> sortByName(int number) {

            if(number==1){
                people.sort(Comparator.comparing(Person::getName));
            }else{
                people.sort(Comparator.comparing(Person::getName).reversed());
            }

            return people;
        }

        @Override
        public List<Person> filterByGender(int number) {

            List<Person> result = new ArrayList<>();

            for(Person person:people){

                if(number==1 && person.getGender()== Gender.FEMALE){
                    result.add(person);
                }

                if(number==2 && person.getGender()== Gender.MALE){
                    result.add(person);
                }

            }

            return result;
        }

        @Override
        public List<Person> clear() {
            people.clear();
            return people;
        }
    }


