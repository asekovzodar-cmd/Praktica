package service;
import enums.Gender;
import model.Animal;
import service.Genericservice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

    public class AnimalServiceImpl implements Genericservice<Animal>{

        List<Animal> animals=new ArrayList<>();

        @Override
        public String add(List<Animal> list) {
            animals.addAll(list);
            return "Successfully added!";
        }

        @Override
        public Animal getById(Long id) {

            for(Animal animal:animals){
                if(animal.getId()==(id)){
                    return animal;
                }
            }
            return null;
        }

        @Override
        public List<Animal> getAll() {
            return animals;
        }

        @Override
        public List<Animal> sortByName(int number) {

            if(number==1){
                animals.sort(Comparator.comparing(Animal::getName));
            }else{
                animals.sort(Comparator.comparing(Animal::getName).reversed());
            }

            return animals;
        }

        @Override
        public List<Animal> filterByGender(int number) {

            List<Animal> result=new ArrayList<>();

            for(Animal animal:animals){

                if(number==1 && animal.getGender()==Gender.FEMALE){
                    result.add(animal);
                }

                if(number==2 && animal.getGender()==Gender.MALE){
                    result.add(animal);
                }

            }

            return result;
        }

        @Override
        public List<Animal> clear() {
            animals.clear();
            return animals;
        }
    }

