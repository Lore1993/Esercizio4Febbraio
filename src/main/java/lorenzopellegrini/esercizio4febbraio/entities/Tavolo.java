package lorenzopellegrini.esercizio4febbraio.entities;

import lorenzopellegrini.esercizio4febbraio.enums.StatoTavolo;

public class Tavolo {

    private static final int MAX_COPERTI = 6;

    private int numero;
    private int coperti;
    private StatoTavolo stato;

    public Tavolo(int numero, int coperti) {
        this.numero = numero;
        setCoperti(coperti);         // Usa il setter per validare
        this.stato = StatoTavolo.LIBERO;  // Di default è libero
    }

    // Getter e Setter manuali per controllare la logica
    public int getNumero() {
        return numero;
    }

    public int getCoperti() {
        return coperti;
    }

    // Setter con validazione: non può superare MAX_COPERTI
    public void setCoperti(int coperti) {
        if (coperti < 1 || coperti > MAX_COPERTI) {
            throw new IllegalArgumentException(
                    "I coperti devono essere tra 1 e " + MAX_COPERTI
            );
        }
        this.coperti = coperti;
    }

    public StatoTavolo getStato() {
        return stato;
    }

    public void setStato(StatoTavolo stato) {
        this.stato = stato;
    }

    @Override
    public String toString() {
        return "Tavolo{" +
                "numero=" + numero +
                ", coperti=" + coperti +
                ", stato=" + stato +
                '}';
    }
}