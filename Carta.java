public class Carta {
    private String color;
    private int numero;
    private String tipo;

    public Carta(String color, int numero) {
        this.color = color;
        this.numero = numero;
        this.tipo = "numero";
    }

    public Carta(String color, int numero, String tipo) {
        this.color = color;
        this.numero = numero;
        this.tipo = tipo;
    }

    public Carta(String tipo) {
        this.tipo = tipo;
        this.color = "Negro";
    }

    public String getColor() { return color; }
    public String getTipo() { return tipo; }
    public int getNumero() { return numero; }

    public void setColor(String color) { this.color = color; }

    public boolean esValida(Carta otra) {
        if (this.tipo.equals("comodin") || this.tipo.equals("+4")) return true;
        if (this.color.equalsIgnoreCase(otra.color)) return true;
        if (this.tipo.equals("numero") && otra.tipo.equals("numero")) {
            return this.numero == otra.numero;
        }
        return this.tipo.equals(otra.tipo);
    }

    public String toString() {
        return tipo.equals("numero") ? color + " " + numero : color + " " + tipo;
    }
}