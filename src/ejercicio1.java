import javax.swing.JOptionPane;
public class ejercicio1
{
    public static void main(String[] args)
    {
        /*Ejercicio 1: Escribir un programa que pregunte 
        al usuario su nombre, y luego lo salude.*/

        String name = JOptionPane.showInputDialog("¿Cómo te llamas?");
        JOptionPane.showMessageDialog(null, "Hola " + name);
    }
}