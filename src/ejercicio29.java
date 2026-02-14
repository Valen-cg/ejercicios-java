import java.util.Scanner;
public class ejercicio29
{
    public static void main(String[] args)
    {
        /*Ejercicio 29: Algoritmo que pida números hasta que se introduzca un cero.
         Debe imprimir la suma y la media de todos los números introducidos.*/

        Scanner scanner = new Scanner(System.in);
        int numero, suma = 0, contador = 0;
        System.out.println("Ingrese un numero (0 para terminar):");
        numero = scanner.nextInt();
        while (numero != 0)
        {
            suma += numero;
            contador++;
            System.out.println("Ingrese un numero (0 para terminar):");
            numero = scanner.nextInt();
        }
        if (contador > 0)
        {
            double promedio = (double) suma / contador;
            System.out.println("La suma de los numeros es: " + suma);
            System.out.println("El promedio de los numeros es: " + promedio);
        } else {
            System.out.println("No se ingresaron numeros.");
        }
        scanner.close();
    }
}