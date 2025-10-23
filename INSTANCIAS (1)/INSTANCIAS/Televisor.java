public class Televisor {
    String modelo;
    String tamaño;
    String marca;
    String material;

    public Televisor(String modelo, String tamaño, String marca, String material) {
        this.modelo = modelo;
        this.tamaño = tamaño;
        this.marca = marca;
        this.material = material;
    }
    public void mostrarInfo() {
        System.out.println("Modelo: " + modelo + ", Tamaño: " + tamaño + ", Marca: " + marca + ", Material: " + material);
    }

    public void Encender(){
        System.out.println("El televisor se ha encendido");
    }
    public void Apagar(){
        System.out.println("El televisor se ha apagado");
    }
    
}

