public class Pared {
    String color;
    String material;
    String altura;
    String ancho;

    public Pared(String color, String material, String altura, String ancho) {
        this.color = color;
        this.material = material;
        this.altura = altura;
        this.ancho = ancho;
    }

    public void mostrarInfo() {
        System.out.println("Color: " + color + ", Material: " + material + ", Altura: " + altura + ", Ancho: " + ancho);
    }

}
