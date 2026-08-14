# 📦 Inventario de Tienda en Java

Programa desarrollado en **Java** para gestionar un inventario básico de productos mediante la consola.

El programa permite registrar diferentes productos, sus cantidades y precios, calcular el valor total del inventario, identificar el producto con mayor precio y mostrar todos los productos registrados.

## 📋 Descripción

Este proyecto utiliza arreglos (`arrays`) para almacenar la información de los productos:

* Nombre del producto.
* Cantidad disponible.
* Precio del producto.

El usuario indica inicialmente cuántos productos desea registrar y posteriormente ingresa la información de cada uno.

El programa también valida que el precio ingresado sea mayor que cero.

## ⚙️ Funcionalidades

El programa permite:

1. Registrar la cantidad de productos.
2. Ingresar el nombre de cada producto.
3. Ingresar la cantidad disponible de cada producto.
4. Ingresar el precio de cada producto.
5. Validar que el precio sea mayor que cero.
6. Calcular el valor total del inventario.
7. Encontrar el producto con el precio más alto.
8. Mostrar la información de todos los productos registrados.

## 🧮 Cálculo del inventario

El valor de cada producto se obtiene mediante:

```text
Valor del producto = Cantidad × Precio
```

El valor total del inventario corresponde a la suma del valor de todos los productos:

```text
Total del inventario = Σ (Cantidad × Precio)
```

## 🛠️ Tecnologías utilizadas

* **Java**
* `Scanner`
* Arreglos (`String[]`, `int[]`, `double[]`)
* Estructuras repetitivas `for` y `while`
* Estructuras condicionales `if`
* Variables y tipos de datos
* Entrada de datos por consola

## 📁 Estructura del proyecto

```text
InventarioTienda/
│
├── InventarioTienda.java
└── README.md
```

## ▶️ Cómo ejecutar el programa

### 1. Verificar que Java esté instalado

En la terminal ejecuta:

```bash
java --version
```

También puedes verificar el compilador:

```bash
javac --version
```

### 2. Compilar el programa

Ubícate en la carpeta donde se encuentra el archivo `InventarioTienda.java` y ejecuta:

```bash
javac InventarioTienda.java
```

### 3. Ejecutar el programa

Después de compilarlo:

```bash
java InventarioTienda
```

## 💻 Ejemplo de ejecución

```text
Bienvenido al inventario de productos
Ingrese la cantidad de productos que desea registrar:
3

Ingrese el nombre del producto 1:
Arroz
Ingrese la cantidad del producto 1:
10
Ingrese el precio del producto 1:
4500

Ingrese el nombre del producto 2:
Leche
Ingrese la cantidad del producto 2:
5
Ingrese el precio del producto 2:
3500

Ingrese el nombre del producto 3:
Cafe
Ingrese la cantidad del producto 3:
4
Ingrese el precio del producto 3:
12000

======================================================
El valor total del inventario es: 75500.0
El precio mayor es el del Cafe con un precio de: 12000.0
======================================================
Producto 1: Arroz, Cantidad: 10, Precio: 4500.0
Producto 2: Leche, Cantidad: 5, Precio: 3500.0
Producto 3: Cafe, Cantidad: 4, Precio: 12000.0
======================================================
```

## 🔎 Validación del precio

El programa verifica que el precio ingresado sea válido:

```java
if (preciosProductos[i] <= 0) {
    while (preciosProductos[i] <= 0) {
        System.out.println("El precio no puede ser negativo ni cero. Ingrese un precio válido: ");
        preciosProductos[i] = sc.nextDouble();
    }
}
```

Si el usuario introduce un precio igual a `0` o negativo, el programa solicita nuevamente el precio hasta que se ingrese un valor válido.

## 📚 Conceptos aprendidos

Este proyecto permite practicar conceptos fundamentales de programación en Java:

* Declaración de variables.
* Tipos de datos.
* Arreglos.
* Ciclos `for`.
* Ciclos `while`.
* Condicionales `if`.
* Entrada de datos con `Scanner`.
* Operaciones matemáticas.
* Búsqueda del valor máximo dentro de un arreglo.
* Recorrido de arreglos mediante índices.

## 👩‍💻 Autor


Proyecto académico desarrollado para practicar programación en **Java**.
