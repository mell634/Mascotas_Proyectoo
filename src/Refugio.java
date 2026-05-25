import java.util.ArrayList;
import java.util.List;

public class Refugio {
    private List<Animal> animales;
    private int proximoId;
    
    public Refugio() {
        this.animales = new ArrayList<>();
        this.proximoId = 1;
    }
    
    public void registrarPerro(String nombre, int edad, String raza) {
        if (edad < 0) {
            System.out.println("Error: La edad no puede ser negativa");
            return;
        }
        Perro perro = new Perro(proximoId, nombre, edad, "ACTIVO", raza);
        animales.add(perro);
        System.out.println("✅ Perro registrado con ID: " + proximoId);
        proximoId++;
    }
    
    public void registrarGato(String nombre, int edad, String color) {
        if (edad < 0) {
            System.out.println("Error: La edad no puede ser negativa");
            return;
        }
        Gato gato = new Gato(proximoId, nombre, edad, "ACTIVO", color);
        animales.add(gato);
        System.out.println("✅ Gato registrado con ID: " + proximoId);
        proximoId++;
    }
    
    public void mostrarTodosLosAnimales() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados");
            return;
        }
        System.out.println("\n--- ANIMALES EN EL REFUGIO ---");
        for (Animal animal : animales) {
            animal.mostrarInfo();
        }
        System.out.println();
    }
    
    public Animal buscarPorId(int id) {
        for (Animal animal : animales) {
            if (animal.getId() == id) {
                return animal;
            }
        }
        return null;
    }
    
    public void hacerSonido(int id) {
        Animal animal = buscarPorId(id);
        if (animal != null) {
            animal.hacerSonido();
        } else {
            System.out.println("Error: Animal no encontrado");
        }
    }
    
    public void cambiarEstado(int id, String nuevoEstado) {
        Animal animal = buscarPorId(id);
        if (animal != null) {
            animal.setEstado(nuevoEstado);
            System.out.println("✅ Estado actualizado a: " + nuevoEstado);
        } else {
            System.out.println("Error: Animal no encontrado");
        }
    }
}
