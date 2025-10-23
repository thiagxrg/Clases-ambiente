public class Ventana {
    String tamaño;
    String modelo;
    String tipo;
    String color;

    public Ventana(String tamaño, String modelo, String tipo, String color) {
        this.tamaño = tamaño;
        this.modelo = modelo;
        this.tipo = tipo;
        this.color = color;
    }

    public void mostrarInfo() {
        System.out.println("Tamaño: " + tamaño + ", Modelo: " + modelo + ", Tipo: " + tipo + ", Color: " + color);
    }

    public void Abrir(){
        System.out.println("La ventana ha sido abierta");
    }
    public void Cerrar(){
        System.out.println("La ventana ha sido cerrada");
    }
    
}
