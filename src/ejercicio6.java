import javax.swing.JOptionPane;
public class ejercicio6
{
    public static void main(String[] args)
    {
        /*Ejercicio 6: Escribir un programa que convierta 
        un valor dado en grados Fahrenheit a grados Celsius.*/

        String fahrenheit = JOptionPane.showInputDialog(null, "Ingrese el valor en grados Fahrenheit");
        float fahrenheitFloat = Float.parseFloat(fahrenheit);
        JOptionPane.showMessageDialog(null, "El valor en grados Celsius es: " 
        + ((fahrenheitFloat - 32) / 1.8));
    }
}