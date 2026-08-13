import java.util.Scanner;

public class InventarioTienda {
    public static void main(String[] args) {
        
        System.out.println("Bienvenido al inventario de productos");
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la cantidad de productos que desea registrar: ");
        int cantidadProductos = sc.nextInt();

        String[] nombresProductos = new String[cantidadProductos];
        int[] cantidadesProductos = new int[cantidadProductos];
        double[] preciosProductos = new double[cantidadProductos];

        for (int i = 0; i < cantidadProductos; i++) {
            System.out.println("Ingrese el nombre del producto " + (i + 1) + ": ");
            nombresProductos[i] = sc.next();
            System.out.println("Ingrese la cantidad del producto " + (i + 1) + ": ");
            cantidadesProductos[i] = sc.nextInt();
            System.out.println("Ingrese el precio del producto " + (i + 1) + ": ");
            preciosProductos[i] = sc.nextDouble();

            if (preciosProductos[i] <= 0 ) {
                while (preciosProductos[i] <= 0) {
                    System.out.println("El precio no puede ser negativo ni cero. Ingrese un precio válido: ");
                    preciosProductos[i] = sc.nextDouble();
                }
            }
        }

        double TotalInventario = 0;
        for (int i = 0; i < cantidadProductos; i++) {
            TotalInventario = TotalInventario + (cantidadesProductos[i] * preciosProductos[i]);
        }

        System.out.println("======================================================");
        System.out.println("El valor total del inventario es: " + TotalInventario);

        double precioMayor = preciosProductos[0];
        String nombreProductoMayor = nombresProductos[0];
        for (int i = 0; i < cantidadProductos; i++) {
            if (preciosProductos[i] > precioMayor) {
                precioMayor = preciosProductos[i];
                nombreProductoMayor = nombresProductos[i];
            }
        }
        System.out.println("El precio mayor es el del " + nombreProductoMayor + " con un precio de: " + precioMayor);

        System.out.println("======================================================");
        for (int i = 0; i < cantidadProductos; i++) {
            System.out.println("Producto " + (i + 1) + ": " + nombresProductos[i] + ", Cantidad: " + cantidadesProductos[i] + ", Precio: " + preciosProductos[i]);
        }
        System.out.println("======================================================");

    }
}