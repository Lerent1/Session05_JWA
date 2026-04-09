package org.example.session05.service;

import org.example.session05.model.Dish;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DishService {

    private static List<Dish> list = new ArrayList<>();

    static {
        list.add(new Dish(1, "Phở bò", 50000, true));
        list.add(new Dish(2, "Bún chả", 45000, false));
    }

    public List<Dish> getAll() {
        return list;
    }

    public Dish findById(int id) {
        return list.stream().filter(d -> d.getId() == id).findFirst().orElse(null);
    }
}