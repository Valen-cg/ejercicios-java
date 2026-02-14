import javax.swing.JOptionPane;
public class ejercicio26
{
    public static void main(String[] args)
    {
        /*Ejercicio 26: Realiza un programa que pida el dí­a de la 
        semana (del 1 al 7) y escriba el dí­a correspondiente. 
        Si introducimos otro número nos da un error.*/

        String dia = JOptionPane.showInputDialog("Ingrese el dia (del 1 al 7)");
        int diaInt = Integer.parseInt(dia);
        if (diaInt == 1)
        {
            JOptionPane.showMessageDialog(null, "Lunes");
        } else {
            if (diaInt == 2)
            {
                JOptionPane.showMessageDialog(null, "Martes");
            } else {
                if (diaInt == 3)
                {
                    JOptionPane.showMessageDialog(null, "Miércoles");
                } else {
                    if (diaInt == 4)
                    {
                        JOptionPane.showMessageDialog(null, "Jueves");
                    } else {
                        if (diaInt == 5)
                        {
                            JOptionPane.showMessageDialog(null, "Viernes");
                        } else {
                            if (diaInt == 6)
                            {
                                JOptionPane.showMessageDialog(null, "Sábado");
                            } else {
                                if (diaInt == 7)
                                {
                                    JOptionPane.showMessageDialog(null, "Domingo");
                                } else {
                                    JOptionPane.showMessageDialog(null, "Error, día no válido");
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}