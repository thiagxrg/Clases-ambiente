public class Interruptor {
    String color;
    String tamaño;
    String tipo;
    String modelo;

    public Interruptor(String color, String tamaño, String tipo, String modelo) {
        this.color = color;
        this.tamaño = tamaño;
        this.tipo = tipo;
        this.modelo = modelo;
    }
    public void mostrarInfo() {
        System.out.println("Color: " + color + ", Tamaño: " + tamaño + ", Tipo: " + tipo + ", Modelo: " + modelo);
    }
    public void Encender() {
        System.out.println("El interruptor está encendido.");
    }
    public void Apagar() {
        System.out.println("El interruptor está apagado.");
    }
    
}
