import java.util.Random;
import javax.swing.JOptionPane;
public class ejercicio28
{
    public static void main(String[] args)
    {
        /*Ejercicio 28: Crea una aplicación que permita adivinar un número. 
        La aplicación genera un número aleatorio del 1 al 100. A continuación 
        va pidiendo números y va respondiendo si el número a adivinar es mayor 
        o menor que el introducido, además de los intentos que te quedan 
        (tienes 10 intentos para acertarlo). El programa termina cuando se acierta 
        el número (además te dice en cuantos intentos lo has acertado), 
        si se llega al limite de intentos te muestra el número que había generado.*/

        Random random = new Random();
        int numeroSecreto = random.nextInt(100) + 1;
        int intentos = 10;
        boolean adivinado = false;
        while (intentos > 0 && !adivinado)
        {
            String numero = JOptionPane.showInputDialog("Adivina el número (1-100)" 
            + "\nTe quedan " + intentos + " intentos" + "\nIngresa un número");
            int numeroInt = Integer.parseInt(numero);
            if (numeroInt == numeroSecreto)
            {
                JOptionPane.showMessageDialog(null, "Correcto");
                adivinado = true;
            } else {
                if (numeroInt < numeroSecreto)
                {
                    JOptionPane.showMessageDialog(null, "El número debe ser mayor");
                } else {
                    JOptionPane.showMessageDialog(null, "El número debe ser menor");
                }
                intentos--;
            }   
        }
        if (!adivinado)
        {
            JOptionPane.showMessageDialog(null, "Ya no te quedan más intentos." + 
            "\nEl número era: " + numeroSecreto);
        }  
    }
}