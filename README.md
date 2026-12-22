

# S1.02 - Excepciones

**Descripción**: Ejercicios en Java para aprender a capturar, lanzar y crear excepciones, haciendo las aplicaciones más robustas ante errores.

## Tecnologías
- Java 21
- IntelliJ IDEA
- Git y GitHub (Gitflow + Conventional Commits)

## Instalación y ejecución
1. Clonar el repositorio: `git clone https://github.com/Amdrew-m/S1.T02-EXCEPTION.git`
2. Abrir la carpeta en IntelliJ IDEA.
3. Ejecutar la clase `Main` del nivel que se quiera probar.

---

## Nivel 1 - Excepciones personalizadas

### Enunciado
Una venta (`Sale`) contiene una lista de productos (`Product`) y calcula su precio total. Si la venta no tiene productos, lanza una excepción personalizada `EmptySaleException`. También se provoca y captura un `IndexOutOfBoundsException`.

### Estructura
```
src/level1/exercise1/
├── Main.java                 → punto de entrada, solo llama a las pruebas
├── SaleDemo.java             → las 3 pruebas
├── Sale.java                 → lista de productos y cálculo del total
├── Product.java              → nombre y precio
└── EmptySaleException.java   → excepción personalizada
```

### Salida esperada
```
Error: Para hacer una venta primero debes añadir productos
Total: 3.95 €
Error: Index 5 out of bounds for length 3
```

### Checked vs unchecked
- **Checked** (`extends Exception`): el compilador obliga a gestionarlas con `try/catch` o `throws`. Si no, no compila.
- **Unchecked** (`extends RuntimeException`): el compilador no obliga a gestionarlas, pero si ocurren y no se capturan, el programa se detiene.

Al final, `EmptySaleException` extiende `RuntimeException`, porque una venta vacía es un error de lógica del programa y no un fallo externo.





## Nivel 2 - Lectura segura del teclado

### Enunciado
ConsoleReader es una clase de utilidad con métodos static para leer datos del teclado de forma segura: byte, int, float, double, char, String y boolean (s/n). Si el usuario escribe algo incorrecto, se muestra un mensaje de error y se vuelve a pedir el dato hasta que sea válido, así la aplicación nunca se cierra por un error de entrada. En los números el error lo detecta Java (InputMismatchException); en readChar y readYesNo se lanza una excepción personalizada (InvalidInputException), porque validan reglas de la aplicación.

### Estructura
```
src/level2/exercise1/
├── Main.java
├── ConsoleReaderDemo.java     → prueba todos los lectores
├── ConsoleReader.java         → métodos static readX con un único Scanner
└── InvalidInputException.java → excepción personalizada (checked)
```
### Decisiones
- Los números usan InputMismatchException (la lanza Java).
- readChar y readYesNo lanzan InvalidInputException porque la regla es nuestra, no de Java.
- ✏️ Los decimales se escriben con punto (23.40).

### Ejemplo de ejecución
```
Introduce tu edad:
U
Error de formato. Vuelve a intentarlo
Introduce tu edad:
23
Edad: 23
Introduce la planta:
12.0
Error de formato. Vuelve a intentarlo
Introduce la planta:
12
Planta: 12
Introduce el precio:
23,40
Error de formato. Vuelve a intentarlo
Introduce el precio:
23.40
Precio: 23.4€
¿Desea continuar? (s/n):
J
Error: Debes escribir s o n
¿Desea continuar? (s/n):
s
La respuesta es: true
Elige una opción (a, b, c o 1, 2, 3):
ab
Error: Debes escribir un solo caracter
Elige una opción (a, b, c o 1, 2, 3):
c
Opción elegida: c
```

## Level 3 – Reservas de cine

### Enunciado
Aplicación de consola para que los vendedores de un cine puedan reservar butacas. Al empezar, se indica el tamaño de la sala: el número de filas y las butacas que tiene cada fila (por ejemplo, 5 filas × 3 butacas = 15 butacas). Así el programa sabe qué butacas existen. Después, un menú permite ver todas las reservas o las de una persona, reservar una butaca, anular una reserva o anular todas las reservas de una persona. Si se introduce un dato incorrecto (una butaca que no existe, ya ocupada o un nombre con números), se muestra un mensaje de error y el programa sigue funcionando.

### Estructura
```
level3.exercise1
├── Main                  → pide filas y butacas y arranca el programa
├── ConsoleUI             → muestra el menú, pide los datos y enseña los mensajes
├── ReservationService    → guarda las reservas y comprueba las reglas
├── Seat                  → una reserva: fila, butaca y nombre
├── SeatAlreadyTakenException
├── SeatAlreadyEmptyException
├── InvalidSeatException
└── InvalidPersonNameException
```

### Lo que he aprendido / decisiones
- Cada clase tiene una sola tarea. `ReservationService` **lanza** las excepciones cuando algo no cumple las reglas, y `ConsoleUI` las **captura** y muestra el mensaje al usuario.
- Las 4 excepciones heredan de `RuntimeException`. Por eso en `start()` uso un solo `catch (RuntimeException e)` que las atrapa todas, y el programa vuelve al menú sin romperse.
- En `Seat` sobrescribí `equals()` y `hashCode()` para que dos butacas sean iguales si tienen la misma fila y el mismo número (el nombre no cuenta). Así `contains()` y `remove()` encuentran la butaca en la lista.
- Reutilicé `ConsoleReader` del nivel 2 para leer números y textos sin errores de formato.

### Ejemplo de ejecución
```
Elige una opcion: 3
Fila: 1
Butaca: 1
Nombre: Ana
Reserva realizada
Elige una opcion: 3
Fila: 1
Butaca: 1
Nombre: Luis
Error: La butaca ya esta ocupada
```