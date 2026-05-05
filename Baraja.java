import java.util.*;

public class Baraja {
    private Stack<Carta> cartas = new Stack<>();

    public Baraja() {
        String[] colores = {"Rojo", "Azul", "Verde", "Amarillo"};

        for (String c : colores) {
            cartas.push(new Carta(c, 0));

            for (int i = 1; i <= 9; i++) {
                cartas.push(new Carta(c, i));
                cartas.push(new Carta(c, i));
            }

            cartas.push(new Carta(c, -1, "salto"));
            cartas.push(new Carta(c, -1, "salto"));
            cartas.push(new Carta(c, -1, "reversa"));
            cartas.push(new Carta(c, -1, "reversa"));
            cartas.push(new Carta(c, -1, "+2"));
            cartas.push(new Carta(c, -1, "+2"));
        }

        for (int i = 0; i < 4; i++) {
            cartas.push(new Carta("comodin"));
            cartas.push(new Carta("+4"));
        }

        Collections.shuffle(cartas);
    }

    public Carta robar() {
        if (cartas.isEmpty()) throw new IllegalStateException("No hay cartas");
        return cartas.pop();
    }

    public void devolverCarta(Carta c) {
        cartas.add(0, c);
    }
}