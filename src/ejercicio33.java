import java.util.Scanner;
public class ejercicio33
{
    public static void main(String[] args)
    {
        /*Ejercicio 33: Escribe un programa que diga si un número introducido 
        por teclado es o no primo. Un número primo es aquel que sólo es divisible 
        entre él mismo y la unidad.*/
        
        Scanner scanner = new Scanner(System.in);
        double base, exponente, resultado = 1;
        System.out.println("Ingrese la base:");
        base = scanner.nextDouble();
        System.out.println("Ingrese el exponente:");
        exponente = scanner.nextDouble();
        for (int i = 1; i <= exponente; i++)
        {
            resultado = resultado * base;
        }  
        System.out.println("El resultado es: " + resultado);
        scanner.close();
   }
}