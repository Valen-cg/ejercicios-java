import java.util.Scanner;
public class ejercicio27
{
    public static void main(String[] args)
    {
        /*Ejercicio 27: Crea una aplicación que pida un número y calcule su factorial 
        (El factorial de un número es el producto de todos los enteros entre 1 y el 
        propio número y se representa por el número seguido de un signo de exclamación. 
        Por ejemplo 5! = 1x2x3x4x5=120)*/
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el numero que desea factorizar:");
        int numero = scanner.nextInt();
        long factorial = 1;
        System.out.println("Los factores de " + numero + " son:");
        for (int i = 1; i <= numero; i++)
        {
            if (numero % i == 0)
            {
                System.out.println(i);
                factorial *= i;
            }
        }
        System.out.println("El producto de los factores de " + numero + " es: " + factorial);
        scanner.close();    
    }
}