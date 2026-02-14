import javax.swing.JOptionPane;
public class ejercicio4
{
    public static void main(String[] args)
    {
        /*Ejercicio 4: Dados los catetos de un triángulo 
        rectángulo, calcular su hipotenusa.*/

        String cateto1 = JOptionPane.showInputDialog("Ingresa la medida del primer cateto");
        String cateto2 = JOptionPane.showInputDialog("Ingresa la medida del segundo cateto");
        float cateto1Float = Float.parseFloat(cateto1);
        float cateto2Float = Float.parseFloat(cateto2);
        JOptionPane.showMessageDialog(null, "La hipotenusa es: " 
        + Math.sqrt((cateto1Float * cateto1Float) + (cateto2Float * cateto2Float)));
    }
}