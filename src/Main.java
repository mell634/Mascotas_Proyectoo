import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Refugio refugio = new Refugio();
        Scanner scanner = new Scanner(System.in);
        boolean activo = true;
        
        System.out.println("🏥 ===== SISTEMA DE REFUGIO DE ANIMALES =====");
        
        while (activo) {
            try {
                System.out.println("\n--- MENÚ ---");
                System.out.println("1. Registrar perro");
                System.out.println("2. Registrar gato");
                System.out.println("3. Mostrar todos los animales");
                System.out.println("4. Buscar animal por ID");
                System.out.println("5. Cambiar estado de un animal");
                System.out.println("6. Hacer sonido de un animal");
                System.out.println("7. Salir");
                System.out.print("Elige una opción: ");
                
                int opcion = scanner.nextInt();
                scanner.nextLine();
                
                switch (opcion) {
                    case 1:
                        System.out.print("Nombre del perro: ");
                        String nombrePerro = scanner.nextLine();
                        System.out.print("Edad: ");
                        int edadPerro = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Raza: ");
                        String raza = scanner.nextLine();
                        refugio.registrarPerro(nombrePerro, edadPerro, raza);
                        break;
                    
                    case 2:
                        System.out.print("Nombre del gato: ");
                        String nombreGato = scanner.nextLine();
                        System.out.print("Edad: ");
                        int edadGato = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Color: ");
                        String color = scanner.nextLine();
                        refugio.registrarGato(nombreGato, edadGato, color);
                        break;
                    
                    case 3:
                        refugio.mostrarTodosLosAnimales();
                        break;
                    
                    case 4:
                        System.out.print("ID del animal a buscar: ");
                        int idBusca = scanner.nextInt();
                        Animal animal = refugio.buscarPorId(idBusca);
                        if (animal != null) {
                            System.out.println("Animal encontrado:");
                            animal.mostrarInfo();
                        } else {
                            System.out.println("❌ Animal no encontrado");
                        }
                        break;
                    
                    case 5:
                        System.out.print("ID del animal: ");
                        int idCambio = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Nuevo estado (ACTIVO/ADOPTADO): ");
                        String nuevoEstado = scanner.nextLine();
                        refugio.cambiarEstado(idCambio, nuevoEstado);
                        break;
                    
                    case 6:
                        System.out.print("ID del animal: ");
                        int idSonido = scanner.nextInt();
                        refugio.hacerSonido(idSonido);
                        break;
                    
                    case 7:
                        System.out.println("👋 Hasta luego!");
                        activo = false;
                        break;
                    
                    default:
                        System.out.println("❌ Opción inválida");
                }
            } catch (Exception e) {
                System.out.println("❌ Error: Ingresa un valor válido");
                scanner.nextLine();
            }
        }
        scanner.close();
    }
}
