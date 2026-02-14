import java.util.Scanner;
public class ejercicio15
{
    public static void main(String[] args)
    {
        /*Ejercicio 15: Algoritmo que pida un número y diga si es positivo, negativo o 0.*/

        Scanner sc = new Scanner(System.in);
        int numero;
        System.out.println("Ingrese un número:");
        numero = sc.nextInt();
        if (numero > 0)
        {
            System.out.println("El número es positivo.");
        } 
        else if (numero < 0)
        {
            System.out.println("El número es negativo.");
        } else {
            System.out.println("El número es cero.");
        }
        sc.close();
    }
}