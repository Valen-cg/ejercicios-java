import javax.swing.JOptionPane;
public class ejercicio18
{
    public static void main(String[] args)
    {
        /*Ejercicio 18: Realiza un algoritmo que calcule la potencia, para ello 
        pide por teclado, la base y el exponente. Pueden ocurrir tres cosas: 
        El exponente sea positivo, sólo tienes que imprimir la potencia. 
        El exponente sea 0, el resultado es 1. 
        El exponente sea negativo, el resultado es 1/potencia con el exponente positivo.*/

        String base = JOptionPane.showInputDialog("Ingrese la base");
        String exponente = JOptionPane.showInputDialog("Ingrese la potencia");
        int baseInt = Integer.parseInt(base);
        int exponenteInt = Integer.parseInt(exponente);
        if (exponenteInt > 0)
        {
            JOptionPane.showMessageDialog(null, "Potencia positiva" 
            + "\nResultado: " + Math.pow(baseInt, exponenteInt));
        } else {
            if (exponenteInt == 0)
            {
                JOptionPane.showMessageDialog(null, "Potencia 0 " 
                + "\nResultado: 1");
            } else {
                double resultado = (1 / Math.pow(baseInt, -exponenteInt));
                JOptionPane.showMessageDialog(null, String.format("Potencia negativa\nResultado: %.6f", resultado));
            }
        }
    }
}