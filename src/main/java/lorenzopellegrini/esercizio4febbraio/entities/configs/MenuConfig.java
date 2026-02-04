package lorenzopellegrini.esercizio4febbraio.entities.configs;

import lorenzopellegrini.esercizio4febbraio.entities.Drink;
import lorenzopellegrini.esercizio4febbraio.entities.Menu;
import lorenzopellegrini.esercizio4febbraio.entities.Pizza;
import lorenzopellegrini.esercizio4febbraio.entities.Topping;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.util.ArrayList;
import java.util.List;

@Configuration
@PropertySource("classpath:application.properties")
public class MenuConfig {

    // ===== TOPPINGS =====
    @Bean
    public Topping mozzarella() {
        return new Topping("Mozzarella", 1.00, 100);
    }

    @Bean
    public Topping tomato() {
        return new Topping("Tomato", 0.25, 70);
    }

    @Bean
    public Topping ham() {
        return new Topping("Ham", 2.00, 97);
    }

    @Bean
    public Topping pineapple() {
        return new Topping("Pineapple", 5.00, 7);
    }

    @Bean
    public Topping pepperoni() {
        return new Topping("Pepperoni", 1.50, 185);
    }

    // ===== DRINKS =====
    @Bean
    public Drink water() {
        return new Drink("Water", 0.80, 10);
    }

    @Bean
    public Drink sprite() {
        return new Drink("Sprite", 1.80, 310);
    }

    @Bean
    public Drink wine() {
        return new Drink("Wine", 0.50, 0);
    }

    // ===== PIZZE =====
    @Bean
    public Pizza margherita() {
        Pizza p = new Pizza("Margherita", 5.00, 799);
        p.addTopping(tomato());
        p.addTopping(mozzarella());
        return p;
    }

    @Bean
    public Pizza hawaiianPizza() {
        Pizza p = new Pizza("Hawaiian Pizza", 6.00, 750);
        p.addTopping(tomato());
        p.addTopping(mozzarella());
        p.addTopping(ham());
        p.addTopping(pineapple());
        return p;
    }

    // ===== MENU =====
    @Bean
    public Menu menu() {
        return new Menu(
                List.of(margherita(), hawaiianPizza()),
                List.of(water(), wine(), sprite()),
                new ArrayList<>(List.of(ham(), pineapple(), pepperoni(), mozzarella(), tomato()))
        );
    }
}
