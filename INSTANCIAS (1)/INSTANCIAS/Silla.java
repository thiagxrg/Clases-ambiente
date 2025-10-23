public class Silla{
    String modelo;
    String material;
    double tamaño;
    String color;

    public Silla(String modelo, String material, double tamaño, String color) {
        this.modelo = modelo;
        this.material = material;
        this.tamaño = tamaño;
        this.color = color;
    }

    public void mostrarInfo() {
        System.out.println("Modelo: " + modelo + ", Material: " + material + ", Tamaño: " + tamaño + " metros, Color: " + color);
    }

    public void Desplazarse(){
        System.out.println("La silla se puede desplazar");
    }
}


