public class Puerta {
    String color;
    String tamaño;
    String modelo;
    String tipo;

    public Puerta(String color, String tamaño, String modelo, String tipo) {
        this.color = color;
        this.tamaño = tamaño;
        this.modelo = modelo;
        this.tipo = tipo;
    }
    public void mostrarInfo() {
        System.out.println("Color: " + color + ", Tamaño: " + tamaño + ", Modelo: " + modelo + ", Tipo: " + tipo);
    }

    public void Abrir() {
        System.out.println("La puerta se ha abierto.");
    }
    public void Cerrar() {
        System.out.println("La puerta se ha cerrado.");
    }

}
