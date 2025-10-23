public class Conector {
    String capacidad;
    String tipo;
    String estado;
    String ubicacion;

    public Conector(String capacidad, String tipo, String estado, String ubicacion) {
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.estado = estado;
        this.ubicacion = ubicacion;
    }

    public void mostrarInfo() {
        System.out.println("Capacidad: " + capacidad + ", Tipo: " + tipo + ", Estado: " + estado + ", Ubicación: " + ubicacion);
    }

    public void SuministrarEnergia(){
        System.out.println("El conector está suministrando energía");
    }
}
