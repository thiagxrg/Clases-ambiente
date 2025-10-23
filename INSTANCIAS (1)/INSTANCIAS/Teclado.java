public class Teclado {
    String color;
    String tamaño;
    String modelo;
    String marca;

    public Teclado(String color, String tamaño, String modelo, String marca) {
        this.color = color;
        this.tamaño = tamaño;
        this.modelo = modelo;
        this.marca = marca;
    }

    public void mostrarInfo() {
        System.out.println("Color: " + color + ", Tamaño: " + tamaño + ", Modelo: " + modelo + ", Marca: " + marca);
    }

    public void ConvertirlasPulsacionesEnTexto(){
        System.out.println("El teclado ha convertido las pulsaciones en texto");
    }
}
