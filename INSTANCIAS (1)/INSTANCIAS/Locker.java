public class Locker {
    String modelo;
    String tamaño;
    String capacidad;
    String material;

    public Locker(String modelo, String tamaño, String capacidad, String material) {
        this.modelo = modelo;
        this.tamaño = tamaño;
        this.capacidad = capacidad;
        this.material = material;
    }

    public void mostrarInfo() {
        System.out.println("Modelo: " + modelo + ", Tamaño: " + tamaño + ", Capacidad: " + capacidad + ", Material: " + material);
    }

    public void Abrir(){
        System.out.println("El locker se ha abierto");
    }

    public void Cerrar(){
        System.out.println("El locker se ha cerrado");
    }
}
