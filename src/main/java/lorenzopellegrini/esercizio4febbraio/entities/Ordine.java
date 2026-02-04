package lorenzopellegrini.esercizio4febbraio.entities;

import lorenzopellegrini.esercizio4febbraio.enums.StatoOrdine;
import lorenzopellegrini.esercizio4febbraio.enums.StatoTavolo;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Ordine {

    private static int contatore = 0;  // Contatore progressivo statico

    private int numeroOrdine;
    private Tavolo tavolo;
    private List<MenuItem> elementi;
    private StatoOrdine stato;
    private LocalTime oraAcquisizione;
    private double costoCoperto;  // Viene passato dal Runner

    public Ordine(Tavolo tavolo, double costoCoperto) {
        contatore++;                                    // Incrementa il contatore
        this.numeroOrdine = contatore;                  // Assegna numero progressivo
        this.tavolo = tavolo;                           // Associa il tavolo
        this.elementi = new ArrayList<>();              // Lista vuota
        this.stato = StatoOrdine.IN_CORSO;              // Di default IN_CORSO
        this.oraAcquisizione = LocalTime.now();         // Ora attuale
        this.costoCoperto = costoCoperto;               // Costo coperto da properties

        // Segna il tavolo come occupato
        tavolo.setStato(StatoTavolo.OCCUPATO);
    }

    // Aggiungi elemento al menu (pizza o drink)
    public void aggiungiElemento(MenuItem elemento) {
        elementi.add(elemento);
    }

    // Aggiungi topping a una pizza specifica nell'ordine
    public void aggiungiToppingAPizza(int indicePizza, Topping topping) {
        long pizzaCount = 0;
        for (MenuItem item : elementi) {
            if (item instanceof Pizza) {
                if (pizzaCount == indicePizza) {
                    ((Pizza) item).addTopping(topping);
                    return;
                }
                pizzaCount++;
            }
        }
        throw new IllegalArgumentException("Pizza non trovata nell'ordine!");
    }

    // Calcola importo totale (elementi + coperti)
    public double getImportoTotale() {
        double totaleElementi = elementi.stream()
                .mapToDouble(MenuItem::getPrice)
                .sum();
        double totaleCoperti = costoCoperto * tavolo.getCoperti();
        return totaleElementi + totaleCoperti;
    }

    // Getter e Setter
    public int getNumeroOrdine() {
        return numeroOrdine;
    }

    public Tavolo getTavolo() {
        return tavolo;
    }

    public List<MenuItem> getElementi() {
        return elementi;
    }

    public StatoOrdine getStato() {
        return stato;
    }

    public void setStato(StatoOrdine stato) {
        this.stato = stato;
        // Se l'ordine è servito, libera il tavolo
        if (stato == StatoOrdine.SERVITO) {
            tavolo.setStato(StatoTavolo.LIBERO);
        }
    }

    public LocalTime getOraAcquisizione() {
        return oraAcquisizione;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n========== ORDINE #").append(numeroOrdine).append(" ==========\n");
        sb.append("Tavolo: ").append(tavolo.getNumero());
        sb.append(" | Coperti: ").append(tavolo.getCoperti());
        sb.append(" | Stato: ").append(stato);
        sb.append(" | Ora: ").append(oraAcquisizione).append("\n");
        sb.append("------------------------------------------\n");

        // Lista elementi
        sb.append("Elementi:\n");
        for (MenuItem item : elementi) {
            sb.append("  - ").append(item.getName());
            sb.append(" | €").append(String.format("%.2f", item.getPrice()));
            sb.append(" | ").append(item.getCalories()).append(" kcal");

            // Se è una pizza, mostra i toppings
            if (item instanceof Pizza) {
                Pizza pizza = (Pizza) item;
                sb.append("\n    Toppings:");
                for (Topping t : pizza.getToppings()) {
                    sb.append("\n      • ").append(t.getName());
                    sb.append(" (+€").append(String.format("%.2f", t.getPrice())).append(")");
                }
            }
            sb.append("\n");
        }

        sb.append("------------------------------------------\n");
        sb.append("Costo elementi: €").append(String.format("%.2f",
                elementi.stream().mapToDouble(MenuItem::getPrice).sum())).append("\n");
        sb.append("Costo coperti: €").append(String.format("%.2f",
                        costoCoperto * tavolo.getCoperti()))
                .append(" (").append(tavolo.getCoperti())
                .append(" x €").append(String.format("%.2f", costoCoperto)).append(")\n");
        sb.append("==========================================\n");
        sb.append("TOTALE: €").append(String.format("%.2f", getImportoTotale())).append("\n");
        sb.append("==========================================\n");

        return sb.toString();
    }
}
