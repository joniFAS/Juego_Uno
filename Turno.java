public class Turno {
    private int turnoActual = 0;
    private int direccion = 1;

    public int getTurnoActual() {
        return turnoActual;
    }

    public void avanzar(int total) {
        turnoActual = (turnoActual + direccion + total) % total;
    }

    public int siguiente(int total) {
        return (turnoActual + direccion + total) % total;
    }

    public void reversa() {
        direccion *= -1;
    }
}