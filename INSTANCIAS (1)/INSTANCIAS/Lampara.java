public class Lampara {
    String color;
    String tamaño;
    String intensidad;
    String modelo;

    public Lampara(String color, String tamaño, String intensidad, String modelo) {
        this.color = color;
        this.tamaño = tamaño;
        this.intensidad = intensidad;
        this.modelo = modelo;
    }
    public void mostrarInfo() {
        System.out.println("Color: " + color + ", Tamaño: " + tamaño + ", Intensidad: " + intensidad + ", Modelo: " + modelo);
    }

    public void Encender(){
        System.out.println("La lampara ha sido encendida");
    }
    public void Apagar(){
        System.out.println("La lampara ha sido apagada");
    }
}
