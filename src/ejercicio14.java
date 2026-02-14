import javax.swing.JOptionPane;
public class ejercicio14
{
    public static void main(String[] args)
    {
        /*Ejercicio 14: Algoritmo que pida dos números e indique si el 
        primero es mayor que el segundo*/      

        String numero1 = JOptionPane.showInputDialog("Ingrese el primer número");
      	String numero2 = JOptionPane.showInputDialog("Ingrese el segundo número");
        float num1Float = Float.parseFloat(numero1);
        float num2Float = Float.parseFloat(numero2);
        if (num1Float > num2Float)
        {
            JOptionPane.showMessageDialog(null, "El primero es mayor que el segundo");
        } else {
            if (num1Float == num2Float)
            {
                JOptionPane.showMessageDialog(null, "El primero es igual que el segundo");
            } else {
                JOptionPane.showMessageDialog(null, "El primero es menor que el segundo");
            }
        }
    }
}