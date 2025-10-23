public class Mouse {
    String tamaño;
    String modelo;
    String marca;
    String color;

    public Mouse(String tamaño, String modelo, String marca, String color) {
        this.tamaño = tamaño;
        this.modelo = modelo;
        this.marca = marca;
        this.color = color;
    }
    public void mostrarInfo() {
        System.out.println("Tamaño: " + tamaño + ", Modelo: " + modelo + ", Marca: " + marca + ", Color: " + color);
    }
    public void EnviarseñalAlComputador(){
        System.out.println("El mouse ha enviado una señal al computador");
    }
}
