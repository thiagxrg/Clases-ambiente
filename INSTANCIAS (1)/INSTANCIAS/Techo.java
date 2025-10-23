public class Techo {
    String color;
    String material;
    String modelo;
    String tamaño;

    public Techo(String color, String material, String modelo, String tamaño) {
        this.color = color;
        this.material = material;
        this.modelo = modelo;
        this.tamaño = tamaño;
    }

    public void mostrarInfo() {
        System.out.println("Color: " + color + ", Material: " + material + ", Modelo: " + modelo + ", Tamaño: " + tamaño);
    }
}
