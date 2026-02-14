import javax.swing.JOptionPane;
public class ejercicio12
{
    public static void main(String[] args)
    {
      /*Ejercicio 12: Dadas dos variables numéricas A y B, 
      que el usuario debe teclear, se pide realizar un algoritmo 
      que intercambie los valores de ambas variables y muestre 
      cuanto valen al final las dos variables. */

      String a = JOptionPane.showInputDialog("Ingrese el valor de A");
      String b = JOptionPane.showInputDialog("Ingrese el valor de B");
      int aInt = Integer.parseInt(a);
      int bInt = Integer.parseInt(b);
      int aux = bInt;
      bInt = aInt;
      aInt = aux;
      JOptionPane.showMessageDialog(null, "El valor de A (intercambiado) es: " 
      + aInt + "\nEl valor de B (intercambiado) es: " + bInt);
    }
}