import javax.swing.JOptionPane;
public class ejercicio7
{
    public static void main(String[] args)
    {
        /*Ejercicio 7: Calcular la media de tres números pedidos por teclado*/

        String numero1 = JOptionPane.showInputDialog(null, "Ingrese el primer número");
        String numero2 = JOptionPane.showInputDialog("Ingrese el segundo número");
        String numero3 = JOptionPane.showInputDialog("Ingrese el tercer número");
        float num1Float = Float.parseFloat(numero1);
        float num2Float = Float.parseFloat(numero2);
        float num3Float = Float.parseFloat(numero3);
        JOptionPane.showMessageDialog(null, "El promedio es: " 
        + ((num1Float + num2Float + num3Float) / 3));
    }
}