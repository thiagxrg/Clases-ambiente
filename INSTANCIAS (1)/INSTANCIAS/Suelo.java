public class Suelo {
    String tipo;
    String color;
    String modelo;
    String estado;

    public Suelo(String tipo, String color, String modelo, String estado) {
        this.tipo = tipo;
        this.color = color;
        this.modelo = modelo;
        this.estado = estado;
    }

    public void mostrarInfo() {
        System.out.println("Tipo: " + tipo + ", Color: " + color + ", Modelo: " + modelo + ", Estado: " + estado);
    }

    
}
