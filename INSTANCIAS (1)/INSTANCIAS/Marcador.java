public class Marcador {
    String color;
    String grosor;
    String tamaño;
    String modelo;

    public Marcador(String color, String grosor, String tamaño, String modelo) {
        this.color = color;
        this.grosor = grosor;
        this.tamaño = tamaño;
        this.modelo = modelo;
    }

    public void mostrarInfo() {
        System.out.println("Color: " + color + ", Grosor: " + grosor + ", Tamaño: " + tamaño + ", modelo: " + modelo);
    }

    public void Escribir(){
        System.out.println("El marcador ha comenzado a escribir");
    }
}
