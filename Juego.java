import java.util.*;

public class Juego {
    private Baraja baraja = new Baraja();
    private ArrayList<Jugador> jugadores = new ArrayList<>();
    private Stack<Carta> pila = new Stack<>();
    private Scanner sc = new Scanner(System.in);
    private Turno turno = new Turno();

    public void iniciar() {
        configurarJugadores();

        for (Jugador j : jugadores) {
            for (int i = 0; i < 7; i++) {
                j.recibirCarta(baraja.robar());
            }
        }

        iniciarPila();

        while (true) {
            Jugador actual = jugadores.get(turno.getTurnoActual());

            System.out.println("\nTurno de: " + actual.getNombre());
            System.out.println("Carta en mesa: " + pila.peek());

            if (actual.esCPU()) turnoCPU(actual);
            else turnoJugador(actual);

            if (actual.getMano().isEmpty()) {
                System.out.println("GANA: " + actual.getNombre());
                break;
            }

            turno.avanzar(jugadores.size());
        }
    }

    void configurarJugadores() {
        System.out.println("Numero de jugadores (2-4): ");
        int n = sc.nextInt();

        jugadores.add(new Jugador("Jugador", false));
        for (int i = 1; i < n; i++) {
            jugadores.add(new Jugador("CPU " + i, true));
        }
    }

    void iniciarPila() {
        while (true) {
            Carta c = baraja.robar();
            if (c.getTipo().equals("numero")) {
                pila.push(c);
                break;
            } else {
                baraja.devolverCarta(c);
            }
        }
    }

    void turnoJugador(Jugador j) {
        while (true) {
            j.mostrarCartas();
            System.out.println("Elige carta o -1 para robar:");

            if (!sc.hasNextInt()) {
                System.out.println("Entrada invalida");
                sc.next();
                continue;
            }

            int op = sc.nextInt();

            if (op == -1) {
                j.recibirCarta(baraja.robar());
                return;
            }

            if (op < 0 || op >= j.getMano().size()) {
                System.out.println("Numero invalido");
                continue;
            }

            Carta c = j.getMano().get(op);

            if (!Reglas.esMovimientoValido(c, pila.peek())) {
                System.out.println("Movimiento invalido");
                continue;
            }

            jugarCarta(c, j);
            j.getMano().remove(op);
            return;
        }
    }

    void turnoCPU(Jugador j) {
        for (int i = 0; i < j.getMano().size(); i++) {
            Carta c = j.getMano().get(i);

            if (Reglas.esMovimientoValido(c, pila.peek())) {
                System.out.println(j.getNombre() + " juega: " + c);
                jugarCarta(c, j);
                j.getMano().remove(i);
                return;
            }
        }

        j.recibirCarta(baraja.robar());
        System.out.println(j.getNombre() + " roba");
    }

    void jugarCarta(Carta c, Jugador actual) {
        pila.push(c);

        switch (c.getTipo()) {
            case "reversa":
                turno.reversa();
                break;
            case "salto":
                turno.avanzar(jugadores.size());
                break;
            case "+2":
                robarCartas(jugadores.get(turno.siguiente(jugadores.size())), 2);
                break;
            case "+4":
                robarCartas(jugadores.get(turno.siguiente(jugadores.size())), 4);
                c.setColor(elegirColor(actual));
                break;
            case "comodin":
                c.setColor(elegirColor(actual));
                break;
        }
    }

    void robarCartas(Jugador j, int n) {
        for (int i = 0; i < n; i++) {
            j.recibirCarta(baraja.robar());
        }
    }

    String elegirColor(Jugador j) {
        if (!j.esCPU()) {
            System.out.println("Elige color: Rojo, Azul, Verde, Amarillo");
            return sc.next();
        }
        String[] colores = {"Rojo", "Azul", "Verde", "Amarillo"};
        return colores[new Random().nextInt(4)];
    }
}