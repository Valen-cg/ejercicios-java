import java.util.Scanner;
public class ejercicio31
{
    public static void main(String[] args)
    {
        /*Ejercicio 31: Escribir un programa que imprima todos los 
        números pares entre dos números que se le pidan al usuario.*/
        
        Scanner scanner = new Scanner(System.in);
        int n1, n2;
        System.out.println("Ingrese el primer numero:");
        n1 = scanner.nextInt();
        System.out.println("Ingrese el segundo numero:");
        n2 = scanner.nextInt();
        if (n1 > n2)
        {
            int auxiliar = n1;
            n1 = n2;  
            n2 = auxiliar;
        }
        System.out.println("Los numeros entre " + n1 + " y " + n2 + " son:");
        for (int i = n1; i < n2; i++)
        {
             if (i % 2 == 0)
            {
                System.out.println(i);
            }
        }
        scanner.close();
    }
}