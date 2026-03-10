import java.util.*;

public class Juego {

    Baraja baraja = new Baraja();
    Jugador jugador = new Jugador("Jugador");
    Jugador cpu = new Jugador("CPU");

    Stack<Carta> pila = new Stack<>();

    Scanner sc = new Scanner(System.in);

    public void iniciar() {

        for (int i = 0; i < 7; i++) {
            jugador.recibirCarta(baraja.robar());
            cpu.recibirCarta(baraja.robar());
        }

        pila.push(baraja.robar());

        while (true) {

            turnoJugador();

            if (jugador.mano.size() == 0) {
                System.out.println("GANASTE!");
                break;
            }

            turnoCPU();

            if (cpu.mano.size() == 0) {
                System.out.println("GANA LA COMPUTADORA");
                break;
            }
        }
    }

    void turnoJugador() {

        System.out.println("\nCarta en mesa: " + pila.peek());
        System.out.println("Tus cartas:");

        jugador.mostrarCartas();

        System.out.println("Elige carta o escribe -1 para robar:");

        if (!sc.hasNextInt()) {
            System.out.println("Numero no valido");
            sc.next();
            return;
        }

        int opcion = sc.nextInt();

        if (opcion == -1) {

            Carta nueva = baraja.robar();

            if (nueva == null) {
                System.out.println("No hay cartas para robar");
                return;
            }

            jugador.recibirCarta(nueva);

            System.out.println("Robaste: " + nueva);

            return;
        }

        if (opcion < 0 || opcion >= jugador.mano.size()) {
            System.out.println("Numero no valido");
            return;
        }

        Carta elegida = jugador.mano.get(opcion);

        if (elegida.esValida(pila.peek())) {

            pila.push(elegida);
            jugador.mano.remove(opcion);

        } else {

            System.out.println("Carta no valida");
        }
    }

    void turnoCPU() {

        System.out.println("\nTurno CPU");

        for (int i = 0; i < cpu.mano.size(); i++) {

            Carta c = cpu.mano.get(i);

            if (c.esValida(pila.peek())) {

                System.out.println("CPU juega: " + c);

                pila.push(c);
                cpu.mano.remove(i);
                return;
            }
        }

        Carta robada = baraja.robar();

        if (robada != null) {
            cpu.recibirCarta(robada);
            System.out.println("CPU roba carta");
        } else {
            System.out.println("No hay cartas en la baraja");
        }
    }
}