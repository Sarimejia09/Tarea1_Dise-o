# Tarea1_Dise-o
Errores y arreglo de código
#1:El ciclo empieza en 1 y los arreglos en java siempre deben empezar con 0.
#2:La condición permite llegar hasta 3 y en el código proporcionado solo aparece de 0 a 2, la posición 3 no existe y genera un error. 
#3:Existe un división entera en el promedio, ya que suma y 3 son valores enteros java primero hace una división entera, cuando debemos convertir los valores a un double. 

Código corregido:

public class TallerErrores {

    public static void main(String[] args) {
        int[] precios = new int[3];

        for (int i = 0; i < 3; i++) {
            precios[i] = i * 1000;
        }

        int suma = precios[0] + precios[1] + precios[2];
        double promedio = suma / 3.0;

        System.out.println("El promedio es: " + promedio);
    }
}
