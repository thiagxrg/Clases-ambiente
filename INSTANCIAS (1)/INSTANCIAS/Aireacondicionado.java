public class Aireacondicionado {
    String modelo;
    String tamaño;
    String color;
    String material;

    public Aireacondicionado(String modelo, String tamaño, String color, String material) {
        this.modelo = modelo;
        this.tamaño = tamaño;
        this.color = color;
        this.material = material;
    }

    public void mostrarInfo() {
        System.out.println("Modelo: " + modelo + ", Tamaño: " + tamaño + ", Color: " + color + ", Material: " + material);
    }

    public void CambiarTemperatura(){
        System.out.println("La temperatura del aire acondicionado ha sido cambiada");
    }
}
