public class Gato extends Animal {
    private String color;
    
    public Gato(int id, String nombre, int edad, String estado, String color) {
        super(id, nombre, edad, estado);
        this.color = color;
    }
    
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
    
    @Override
    public void hacerSonido() {
        System.out.println("🐱 " + getNombre() + " maúlla: ¡Miau miau!");
    }
    
    @Override
    public void mostrarInfo() {
        System.out.println("ID: " + getId() + " | Nombre: " + getNombre() + " | Edad: " + getEdad() + 
                         " | Estado: " + getEstado() + " | Color: " + color + " | Tipo: GATO");
    }
}
