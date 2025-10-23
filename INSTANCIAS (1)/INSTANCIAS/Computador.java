public class Computador {
    String modelo;
    String marca;
    String tipo;
    String tamaño;
    String color;

    public Computador(String modelo, String marca, String tipo, String tamaño, String color) {
        this.modelo = modelo;
        this.marca = marca;
        this.tipo = tipo;
        this.tamaño = tamaño;
        this.color = color;
    }

    public void mostrarInfo() {
        System.out.println("Modelo: " + modelo + ", Marca: " + marca + ", Tipo: " + tipo + ", Tamaño: " + tamaño + ", Color: " + color);
    }
    public void Encender(){
        System.out.println("El computador se ha encendido");
    }
    public void Apagar(){
        System.out.println("El computador se ha apagado");
    }
}
