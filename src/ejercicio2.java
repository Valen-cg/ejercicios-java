import javax.swing.JOptionPane;
public class ejercicio2
{
    public static void main(String[] args)
    {
        /*Ejercicio 2: Escribir un programa que pregunte 
        al usuario su edad, y luego le diga cuántos años tendrá en 10 años.*/

        String nombre = JOptionPane.showInputDialog("¿Cómo te llamas?");
        String edad = JOptionPane.showInputDialog("¿Cuántos años tienes?");
        int baseInt = Integer.parseInt(edad);
        JOptionPane.showMessageDialog(null, "Hola " + nombre + 
        ", en 10 años tendrás " + (baseInt + 10) + " años");
    }
}