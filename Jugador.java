import java.util.*;

public class Jugador {
    private String nombre;
    private boolean esCPU;
    private ArrayList<Carta> mano = new ArrayList<>();

    public Jugador(String nombre, boolean esCPU) {
        this.nombre = nombre;
        this.esCPU = esCPU;
    }

    public String getNombre() { return nombre; }
    public boolean esCPU() { return esCPU; }
    public ArrayList<Carta> getMano() { return mano; }

    public void recibirCarta(Carta c) {
        mano.add(c);
    }

    public void mostrarCartas() {
        for (int i = 0; i < mano.size(); i++) {
            System.out.println(i + " -> " + mano.get(i));
        }
    }
}