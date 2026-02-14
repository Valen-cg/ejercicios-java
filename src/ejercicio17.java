import java.util.Scanner;
public class ejercicio17
{
    public static void main(String[] args)
    {
        /*Ejercicio 17: Escribe un programa que pida un nombre de 
        usuario y una contraseña y si se ha introducido correctamente 
        indicar "Has entrado al sistema", sino se da un mensaje de error.*/

        Scanner sc = new Scanner(System.in);
        String nombre, contraseña;
        System.out.println("Ingrese su nombre de usuario:");
        nombre = sc.nextLine();
        System.out.println("Ingrese su contraseña:");
        contraseña = sc.nextLine();
            if (nombre.equals("michell") && contraseña.equals("1234"))
            {
                System.out.println("Bienvenido, " + nombre + "!" + "\nHas entrado al sistema.");
            } 
            else {
                System.out.println("Error: Nombre de usuario o contraseña incorrectos.");
            }
        sc.close();
    }
}