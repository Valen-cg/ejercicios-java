import java.util.Scanner;
public class ejercicio21
{
    public static void main(String[] args) throws Exception
    {
        /*Escribir un programa que lea un año indicar si es bisiesto.
        Nota: un año es bisiesto si es un número divisible por 4, pero 
        no si es divisible por 100, excepto que también sea divisible por 400.*/
        
        Scanner scanner = new Scanner(System.in);
        int a;
        System.out.println("Ingrese el año:");
        a = scanner.nextInt();
        if(a % 4 == 0 && a % 100 != 0 || a % 400 == 0)
        {
            System.out.println("El año Si es bisiesto.");
        } else {
            System.out.println("El año NO es bisiesto.");
        }
        scanner.close();
    }
}