public class Borrador {
    String color;
    String tamaño;
    String modelo;
    String marca;

    public Borrador(String color, String tamaño, String modelo, String marca) {
        this.color = color;
        this.tamaño = tamaño;
        this.modelo = modelo;
        this.marca = marca;
    }

    public void mostrarInfo() {
        System.out.println("Color: " + color + ", Tamaño: " + tamaño + ", Modelo: " + modelo + ", Marca: " + marca);
    }

    public void Borrar(){
        System.out.println("El borrador ha sido utilizado");
    }
}
