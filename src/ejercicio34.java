import javax.swing.JOptionPane;
public class ejercicio34
{
    public static void main(String[] args)
    {
        /*Ejercicio 34: Una empresa les paga a sus empleados con base en 
        las horas trabajadas en la semana. Realice un algoritmo para determinar 
        el sueldo semanal de N trabajadores y, además, calcule cuánto pagó la 
        empresa por los N empleados.*/

        float sueldo, total = 0;
        String valorHoras = JOptionPane.showInputDialog("Ingrese el valor por hora");
        float valorHorasFloat = Float.parseFloat(valorHoras);
        String n = JOptionPane.showInputDialog("Ingrese el número de trabajadores");
        int nInt = Integer.parseInt(n);
        for (int i = 1; i <= nInt; i++)
        {
            String horas = JOptionPane.showInputDialog("Ingrese las horas trabajadas del empleado " + i);
            float horasFloat = Float.parseFloat(horas);
            sueldo = horasFloat * valorHorasFloat;
            JOptionPane.showMessageDialog(null, "El sueldo del empleado " + i 
            + " es: " + sueldo);
            total = total + sueldo;
        }
        JOptionPane.showMessageDialog(null, "El total pagado por la empresa es: " 
        + total);
    }
}