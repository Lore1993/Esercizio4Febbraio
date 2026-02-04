package lorenzopellegrini.esercizio4febbraio;

import lorenzopellegrini.esercizio4febbraio.entities.Drink;
import lorenzopellegrini.esercizio4febbraio.entities.Menu;
import lorenzopellegrini.esercizio4febbraio.entities.Pizza;
import lorenzopellegrini.esercizio4febbraio.entities.configs.MenuConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class MenuConfigTest {

    @Autowired
    private MenuConfig menuConfig;

    @Autowired
    private Menu menu;

    //  TEST 1: Verifica che la Margherita abbia i topping corretti
    @Test
    void testMargheritaHasCorrectToppings() {
        Pizza margherita = menuConfig.margherita();


        int numberOfToppings = margherita.getToppings().size();
        boolean hasMozzarella = margherita.getToppings().stream()
                .anyMatch(t -> t.getName().equals("Mozzarella"));
        boolean hasTomato = margherita.getToppings().stream()
                .anyMatch(t -> t.getName().equals("Tomato"));

        assertEquals(2, numberOfToppings, "La Margherita deve avere 2 toppings");
        assertTrue(hasMozzarella, "La Margherita deve avere la Mozzarella");
        assertTrue(hasTomato, "La Margherita deve avere il Tomato");
    }

    // TEST 2: Verifica che il prezzo della Margherita sia corretto
    @Test
    void testMargheritaPriceCalculation() {

        Pizza margherita = menuConfig.margherita();


        double prezzoBase = 5.00;
        double prezzoMozzarella = 1.00;
        double prezzoTomato = 0.25;
        double prezzoAtteso = prezzoBase + prezzoMozzarella + prezzoTomato;


        assertEquals(prezzoAtteso, margherita.getPrice(), 0.01,
                "Il prezzo della Margherita deve essere " + prezzoAtteso);
    }

    //  TEST 3: Verifica che l'Hawaiian Pizza abbia 4 toppings
    @Test
    void testHawaiianPizzaHasFourToppings() {

        Pizza hawaiianPizza = menuConfig.hawaiianPizza();


        int numberOfToppings = hawaiianPizza.getToppings().size();


        assertEquals(4, numberOfToppings,
                "L'Hawaiian Pizza deve avere 4 toppings (Tomato, Mozzarella, Ham, Pineapple)");


        boolean hasPineapple = hawaiianPizza.getToppings().stream()
                .anyMatch(t -> t.getName().equals("Pineapple"));
        assertTrue(hasPineapple, "L'Hawaiian Pizza deve avere l'ananas!");
    }

    // TEST 4: Verifica che il Menu contenga tutti gli elementi
    @Test
    void testMenuContainsAllItems() {

        Menu menu = menuConfig.menu();

//s
        int numeroPizze = menu.getPizzas().size();
        int numeroDrinks = menu.getDrinks().size();
        int numeroToppings = menu.getToppings().size();


        assertEquals(2, numeroPizze, "Il menu deve avere 2 pizze");
        assertEquals(3, numeroDrinks, "Il menu deve avere 3 drinks");
        assertEquals(5, numeroToppings, "Il menu deve avere 5 toppings disponibili");
    }

    // TEST 5: Verifica che i drink abbiano le calorie corrette
    @Test
    void testDrinksCaloriesAndPrices() {

        Drink water = menuConfig.water();
        Drink sprite = menuConfig.sprite();
        Drink wine = menuConfig.wine();


        assertEquals(10, water.getCalories(), "L'acqua deve avere 10 calorie");
        assertEquals(310, sprite.getCalories(), "La Sprite deve avere 310 calorie");
        assertEquals(0, wine.getCalories(), "Il vino deve avere 0 calorie");


        assertEquals(0.80, water.getPrice(), 0.01, "L'acqua deve costare €0.80");
        assertEquals(1.80, sprite.getPrice(), 0.01, "La Sprite deve costare €1.80");
        assertEquals(0.50, wine.getPrice(), 0.01, "Il vino deve costare €0.50");
    }


}