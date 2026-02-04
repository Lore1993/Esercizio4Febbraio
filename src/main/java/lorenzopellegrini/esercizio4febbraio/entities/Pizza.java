package lorenzopellegrini.esercizio4febbraio.entities;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class Pizza implements MenuItem {

    private String name;
    private double price;
    private int calories;
    private List<Topping> toppings = new ArrayList<>();

    public Pizza(String name, double price, int calories) {
        this.name = name;
        this.price = price;
        this.calories = calories;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
        price += topping.getPrice();
        calories += topping.getCalories();
    }
}