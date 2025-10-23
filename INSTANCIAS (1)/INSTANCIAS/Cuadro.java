public class Cuadro {
    String color;
    String tipo;
    String tamaño;

    public Cuadro(String color, String tipo, String tamaño) {
        this.color = color;
        this.tipo = tipo;
        this.tamaño = tamaño;
    }
    public void mostrarInfo() {
        System.out.println("Color: " + color + ", Tipo: " + tipo + ", Tamaño: " + tamaño);
    }
}
