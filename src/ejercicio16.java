import javax.swing.JOptionPane;
public class ejercicio16
{
    public static void main(String[] args)
    {
        /*Ejercicio 16: Escribe un programa que lea un número 
        e indique si es par o impar.*/

        String numero = JOptionPane.showInputDialog("Ingrese el número");
        int numeroInt = Integer.parseInt(numero);
        if (numeroInt % 2 == 0)
        {
            JOptionPane.showMessageDialog(null, "El número es par");
        } else {
            JOptionPane.showMessageDialog(null, "El número es impar");
        }
    }
}