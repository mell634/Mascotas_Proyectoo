public class Perro extends Animal {
    private String raza;
    
    public Perro(int id, String nombre, int edad, String estado, String raza) {
        super(id, nombre, edad, estado);
        this.raza = raza;
    }
    
    public String getRaza() {
        return raza;
    }
    
    public void setRaza(String raza) {
        this.raza = raza;
    }
    
    @Override
    public void hacerSonido() {
        System.out.println("🐕 " + getNombre() + " ladra: ¡Guau guau!");
    }
    
    @Override
    public void mostrarInfo() {
        System.out.println("ID: " + getId() + " | Nombre: " + getNombre() + " | Edad: " + getEdad() + 
                         " | Estado: " + getEstado() + " | Raza: " + raza + " | Tipo: PERRO");
    }
}
