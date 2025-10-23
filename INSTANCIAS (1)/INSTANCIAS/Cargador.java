public class Cargador {
    String marca;
    String tamaño;
    String color;
    String modelo;

    public Cargador(String marca, String tamaño, String color, String modelo) {
        this.marca = marca;
        this.tamaño = tamaño;
        this.color = color;
        this.modelo = modelo;
    }

    public void mostrarInfo() {
        System.out.println("Marca: " + marca + ", Tamaño: " + tamaño + ", Color: " + color + ", Modelo: " + modelo);
    }

    public void ConvertirEnergia(){
        System.out.println("El cargador ha convertido la energia alterna a continua");
    }
}
