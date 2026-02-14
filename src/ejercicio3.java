import javax.swing.JOptionPane;

public class ejercicio3
{
    public static void main(String[] args)
    {
        /*Ejercicio 3: Calcular el perímetro y área de 
        un rectángulo dada su base y su altura.*/

        String base = JOptionPane.showInputDialog("Ingresa la base del rectángulo");
        String altura = JOptionPane.showInputDialog("Ingresa la altura del rectángulo");
        float baseFloat = Float.parseFloat(base);
        float alturaFloat = Float.parseFloat(altura);
        JOptionPane.showMessageDialog(null, "El perímetro del rectángulo es: " 
        + ((baseFloat * 2) + alturaFloat * 2) + "\nEl área del rectángulo es: " 
        + (baseFloat * alturaFloat));
    }
}
