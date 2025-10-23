public class Mesa {
    String color;
    double tamaño;
    String material;
    String capacidad;

    public Mesa(String color, double tamaño, String material, String capacidad) {
        this.color = color;
        this.tamaño = tamaño;
        this.material = material;
        this.capacidad = capacidad;
    }
    public void mostrarInfo() {
    System.out.println("Color: " + color + ", Tamaño: " + tamaño + " metros, Material: " + material + ", Capacidad: " + capacidad + "\n");
    }

}





