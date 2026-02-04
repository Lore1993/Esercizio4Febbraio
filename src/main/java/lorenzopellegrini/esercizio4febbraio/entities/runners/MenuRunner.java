package lorenzopellegrini.esercizio4febbraio.entities.runners;

import lombok.extern.slf4j.Slf4j;
import lorenzopellegrini.esercizio4febbraio.entities.*;
import lorenzopellegrini.esercizio4febbraio.enums.StatoOrdine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component  // ← Dice a Spring: "Questa è una classe gestita da te"
@Slf4j      // ← Lombok: crea automaticamente il logger
public class MenuRunner implements CommandLineRunner {

    // Inietta il Menu creato in MenuConfig
    @Autowired
    private Menu menu;

    // Legge il valore di coperto.prezzo da application.properties
    @Value("${coperto.prezzo}")
    private double costoCoperto;

    @Override
    public void run(String... args) throws Exception {

        // ===== 1. STAMPA IL MENU =====
        log.info("========== MENU DISPONIBILE ==========");

        log.info("\n--- PIZZE ---");
        for (Pizza pizza : menu.getPizzas()) {
            log.info("  {} | €{} | {} kcal | Toppings: {}",
                    pizza.getName(),
                    String.format("%.2f", pizza.getPrice()),
                    pizza.getCalories(),
                    pizza.getToppings().stream()
                            .map(Topping::getName)
                            .reduce((a, b) -> a + ", " + b)
                            .orElse("nessuno"));
        }

        log.info("\n--- DRINKS ---");
        for (Drink drink : menu.getDrinks()) {
            log.info("  {} | €{} | {} kcal",
                    drink.getName(),
                    String.format("%.2f", drink.getPrice()),
                    drink.getCalories());
        }

        log.info("\n--- TOPPINGS EXTRA ---");
        for (Topping topping : menu.getToppings()) {
            log.info("  {} | +€{} | {} kcal",
                    topping.getName(),
                    String.format("%.2f", topping.getPrice()),
                    topping.getCalories());
        }

        log.info("\nCosto coperto: €{}", String.format("%.2f", costoCoperto));
        log.info("======================================\n");

        // ===== 2. CREA UN TAVOLO =====
        Tavolo tavolo1 = new Tavolo(1, 3);  // Tavolo numero 1, 3 coperti
        log.info("Tavolo creato: {}", tavolo1);

        // ===== 3. CREA UN ORDINE =====
        Ordine ordine = new Ordine(tavolo1, costoCoperto);
        log.info("Ordine creato per tavolo {}", tavolo1.getNumero());

        // ===== 4. AGGIUNGI ELEMENTI ALL'ORDINE =====

        // Aggiungi una Margherita
        Pizza margherita = menu.getPizzas().get(0);
        ordine.aggiungiElemento(margherita);
        log.info("Aggiunta: {}", margherita.getName());

        // Aggiungi un topping extra alla Margherita (pepperoni)
        Topping pepperoni = menu.getToppings().get(2); // pepperoni è al terzo posto
        ordine.aggiungiToppingAPizza(0, pepperoni);    // 0 = prima pizza nell'ordine
        log.info("Aggiunto topping {} alla prima pizza", pepperoni.getName());

        // Aggiungi una Hawaiian Pizza
        Pizza hawaiianPizza = menu.getPizzas().get(1);
        ordine.aggiungiElemento(hawaiianPizza);
        log.info("Aggiunta: {}", hawaiianPizza.getName());

        // Aggiungi due drink
        Drink water = menu.getDrinks().get(0);
        ordine.aggiungiElemento(water);
        log.info("Aggiunto: {}", water.getName());

        Drink wine = menu.getDrinks().get(1);
        ordine.aggiungiElemento(wine);
        log.info("Aggiunto: {}", wine.getName());

        // ===== 5. STAMPA L'ORDINE =====
        log.info("{}", ordine);

        // ===== 6. CAMBIA STATO ORDINE =====
        ordine.setStato(StatoOrdine.PRONTO);
        log.info("Stato ordine aggiornato a: {}", ordine.getStato());
        log.info("Stato tavolo: {}", tavolo1.getStato());

        ordine.setStato(StatoOrdine.SERVITO);
        log.info("Stato ordine aggiornato a: {}", ordine.getStato());
        log.info("Stato tavolo dopo servizio: {}", tavolo1.getStato()); // Diventa LIBERO
    }
}