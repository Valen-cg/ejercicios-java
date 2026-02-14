import java.util.Scanner;
public class ejercicio19
{
    public static void main(String[] args)
    {
        /*Ejercicio 19: Algoritmo que pida tres números y los muestre 
        ordenados (de mayor a menor)*/
        
        Scanner scanner = new Scanner(System.in);
        double n1, n2, n3;
        System.out.println("Ingrese el primer número:");
        n1 = scanner.nextDouble();
        System.out.println("Ingrese el segundo número:");
        n2 = scanner.nextDouble();
        System.out.println("Ingrese el tercer número:");
        n3 = scanner.nextDouble();
        if (n1 >= n2 && n1 >= n3)
        {
            if(n2>=n3)
            {
                System.out.println("El mayor es: " + n1 + "\nEl de la mitad es: " + n2 + "\nEl menor es: " + n3);
            }
            else {
                System.out.println("El mayor es: " + n1 + "\nEl de la mitad es: " + n3 + "\nEl menor es: " + n2);
            } 
        }  
        else if (n2 >= n1 && n2 >= n3)
        {
            if(n1>=n3)
            {
                System.out.println("El mayor es: " + n2 + "\nEl de la mitad es: " + n1 + "\nEl menor es: " + n3);
            } 
            else {
                System.out.println("El mayor es: " + n2 + "\nEl de la mitad es: " + n3 + "\nEl menor es: " + n1);
            }
        } 
        else
        {
            if(n1>=n2)
            {
                System.out.println("El mayor es: " + n3 + "\nEl de la mitad es: " + n1 + "\nEl menor es: " + n2);
            } 
            else {
                System.out.println("El mayor es: " + n3 + "\nEl de la mitad es: " + n2 + "\nEl menor es: " + n1);
            }
        }
     scanner.close();
   }
}