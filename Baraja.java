import java.util.*;

public class Baraja {

    Stack<Carta> cartas = new Stack<>();

    public Baraja() {

        String[] colores = {"Rojo", "Azul", "Verde", "Amarillo"};

        for (String c : colores) {
            for (int i = 0; i <= 9; i++) {
                cartas.push(new Carta(c, i));
            }
        }

        Collections.shuffle(cartas);
    }

    public Carta robar() {

        if (cartas.empty()) {
            return null;
        }

        return cartas.pop();
    }
}