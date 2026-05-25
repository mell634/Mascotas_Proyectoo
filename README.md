# Sistema de Refugio de Animales

## Descripción
Sistema en Java consola que permite gestionar un refugio de animales. Los usuarios pueden registrar perros y gatos, ver el listado de animales, buscar por ID, cambiar estado de adopción y escuchar los sonidos que hacen.

## Estudiante
mell634

## Estructura de clases

```
Animal.java          - Clase base que representa un animal genérico
├── Perro.java       - Subclase para perros con atributo raza
└── Gato.java        - Subclase para gatos con atributo color
Refugio.java         - Clase gestora que maneja la colección de animales
Main.java            - Clase principal con menú en consola
```

## Conceptos aplicados

- **Clases y Objetos**: Representación de animales
- **Encapsulamiento**: Atributos privados con getters/setters
- **Herencia**: Perro y Gato heredan de Animal
- **Polimorfismo**: Sobrescritura de métodos (hacerSonido, mostrarInfo)
- **Colecciones**: ArrayList para almacenar animales
- **Validaciones**: Control de edad negativa
- **Manejo de excepciones**: Try/catch para entradas inválidas

## Instrucciones de compilación y ejecución

### Compilar
```bash
javac src/*.java
```

### Ejecutar
```bash
java -cp src Main
```

## Funcionalidades del menú

1. **Registrar perro** - Agregar un nuevo perro al refugio
2. **Registrar gato** - Agregar un nuevo gato al refugio
3. **Mostrar todos los animales** - Listar todos los animales registrados
4. **Buscar animal por ID** - Buscar información de un animal específico
5. **Cambiar estado de un animal** - Marcar como ADOPTADO o ACTIVO
6. **Hacer sonido de un animal** - Escuchar el sonido del animal (polimorfismo)
7. **Salir** - Terminar la aplicación

## Ejemplo de uso

```
Registra un perro: "Firulais", edad 3, raza "Pastor"
Registra un gato: "Michi", edad 2, color "Naranja"
Muestra los animales
Busca por ID 1
Cambia estado a ADOPTADO
Escucha el sonido del animal
```

## Validaciones incluidas

- No se aceptan edades negativas
- Control de opciones inválidas en el menú
- Manejo de errores al ingresar números
- Validación de IDs existentes
