public class Tablero {
    String material;
    String color;
    double tamaño;
    String modelo;

    public Tablero(String material, String color, double tamaño, String modelo) {
        this.material = material;
        this.color = color;
        this.tamaño = tamaño;
        this.modelo = modelo;
    }

    public void mostrarInfo() {
        System.out.println("Material: " + material + ", Color: " + color + ", Tamaño: " + tamaño + " metros, Modelo: " + modelo);
    }
}
