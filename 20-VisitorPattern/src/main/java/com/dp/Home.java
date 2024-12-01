package com.dp;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: Admin
 * @DateTime: 2024-12-01 10:39
 * @Description: Home
 */
public class Home {

    private final List<Animal> animalList = new ArrayList<>();

    public void addAnimal(Animal animal) {
        animalList.add(animal);
    }

    public void action(Person person) {
        animalList.forEach(animal -> animal.accept(person));
    }
}
