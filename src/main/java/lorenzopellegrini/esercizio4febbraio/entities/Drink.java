package lorenzopellegrini.esercizio4febbraio.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Drink implements MenuItem {
    private String name;
    private double price;
    private int calories;
}