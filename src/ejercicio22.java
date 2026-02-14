import javax.swing.JOptionPane;
public class ejercicio22
{
    public static void main(String[] args)
    {
        /*Ejercicio 22: Escribe un programa que reciba un mes 
        y diga cuantos dias tiene este mes. */

        String mes = JOptionPane.showInputDialog("Ingrese el nombre del mes");
        if (mes.equalsIgnoreCase("enero") || mes.equalsIgnoreCase("marzo") 
        || mes.equalsIgnoreCase("mayo") || mes.equalsIgnoreCase("julio") 
        || mes.equalsIgnoreCase("agosto") || mes.equalsIgnoreCase("octubre") 
        || mes.equalsIgnoreCase("diciembre"))
        {
            JOptionPane.showMessageDialog(null, "El mes tiene 31 días");
        } else {
            if (mes.equalsIgnoreCase("abril") || mes.equalsIgnoreCase("junio") 
            || mes.equalsIgnoreCase("septiembre") 
            || mes.equalsIgnoreCase("noviembre"))
            {
                JOptionPane.showMessageDialog(null, "El mes tiene 30 días");
            } else {
                if (mes.equalsIgnoreCase("febrero"))
                {
                    String year = JOptionPane.showInputDialog("Ingrese el año");
                    int yearInt = Integer.parseInt(year);
                    if ((yearInt % 4 == 0 && yearInt % 100 != 0) || (yearInt % 400 == 0))
                    {
                        JOptionPane.showMessageDialog(null, "El mes tiene 29 días");
                    } else {
                        JOptionPane.showMessageDialog(null, "El mes tiene 28 días");
                    }
                }
            }
        }
    }
}