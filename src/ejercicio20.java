import javax.swing.JOptionPane;
public class ejercicio20
{
    public static void main(String[] args)
    {
        /*Ejercicio 20: Programa que lea 3 datos de entrada A, B y C. 
        Estos corresponden a las dimensiones de los lados de un triángulo. 
        El programa debe determinar que tipo de triángulo es, teniendo en cuenta: 
        Si se cumple Pitágoras entonces es triángulo rectángulo. 
        Si sólo dos lados del triángulo son iguales entonces es isósceles. 
        Si los 3 lados son iguales entonces es equilátero. 
        Si no se cumple ninguna de las condiciones anteriores, es escaleno.*/

        String A = JOptionPane.showInputDialog("Ingrese el valor de A");
        String B = JOptionPane.showInputDialog("Ingrese el valor de B");
        String C = JOptionPane.showInputDialog("Ingrese el valor de C");
        float AFloat = Float.parseFloat(A);
        float BFloat = Float.parseFloat(B);
        float CFloat = Float.parseFloat(C);
        if ((AFloat*AFloat == BFloat*BFloat + CFloat*CFloat) 
        || (CFloat*CFloat == AFloat*AFloat + BFloat*BFloat))
        {
            JOptionPane.showMessageDialog(null, "Es triángulo rectángulo");
        } else {
            if (((AFloat == BFloat) && (AFloat != CFloat)) || ((BFloat == CFloat) && (BFloat != AFloat)) 
                || ((CFloat == AFloat) && (CFloat != BFloat)))
            {
                JOptionPane.showMessageDialog(null, "Es triángulo isósceles");
            } else {
                if ((AFloat == BFloat) && (AFloat == CFloat) && (BFloat == CFloat))
                {
                    JOptionPane.showMessageDialog(null, "Es triángulo equilátero");
                } else {
                    JOptionPane.showMessageDialog(null, "Es triángulo escaleno");
                }
            }
        }
    }
}