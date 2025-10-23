public class PaletaSeñalizadora {
    String color;
    String tamaño;
    String texto;


    public PaletaSeñalizadora(String color, String tamaño, String texto) {
        this.color = color;
        this.tamaño = tamaño;
        this.texto = texto;
    }

    public void mostrarInfo() {
        System.out.println("Color: " + color + ", Tamaño: " + tamaño + ", Texto: " + texto);
    }
    
}
