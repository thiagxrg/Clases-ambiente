public class Impresora {
    String color;
    String tamaño;
    String modelo;
    String tipo;

    public Impresora(String color, String tamaño, String modelo, String tipo) {
        this.color = color;
        this.tamaño = tamaño;
        this.modelo = modelo;
        this.tipo = tipo;
    }

    public void mostrarInfo() {
        System.out.println("Color: " + color + ", Tamaño: " + tamaño + ", Modelo: " + modelo + ", Tipo: " + tipo);
    }
    public void Imprimir(){
        System.out.println("La impresora ha comenzado a imprimir");
    }
    public void Escanear(){
        System.out.println("La impresora ha comenzado a escanear");
    }
}
