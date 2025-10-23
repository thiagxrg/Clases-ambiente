public class Escritorio {
    String modelo;
    String tipo;
    String capacidad;
    String tamaño;

    public Escritorio(String modelo, String tipo, String capacidad, String tamaño) {
        this.modelo = modelo;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.tamaño = tamaño;
    }

    public void mostrarInfo() {
        System.out.println("Modelo: " + modelo + ", Tipo: " + tipo + ", Capacidad: " + capacidad + ", Tamaño: " + tamaño);
    }

    
}
