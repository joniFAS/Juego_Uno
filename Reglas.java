public class Reglas {

    public static boolean esMovimientoValido(Carta c, Carta cima) {
        return c.esValida(cima);
    }

    public static int cartasARobar(Carta c) {
        if (c.getTipo().equals("+2")) return 2;
        if (c.getTipo().equals("+4")) return 4;
        return 0;
    }
}