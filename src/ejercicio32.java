import java.util.Scanner;
public class ejercicio32
{
   public static void main(String[] args)
   {
        /*Ejercicio 32: Realizar una algoritmo que muestre la tabla 
        de multiplicar de un número introducido por teclado.*/
        
        Scanner scanner = new Scanner(System.in);
        int numero;
        System.out.println("Ingrese un numero:");
        numero = scanner.nextInt();
        for (int i = 1; i <= 10; i++)
        {
            System.out.println(numero + "x" + i + " = " + (numero * i));
        }  
        scanner.close();
    }
}