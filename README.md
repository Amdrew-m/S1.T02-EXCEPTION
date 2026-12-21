# S1.02-exceptions
## Level 1 - Exceptions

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
