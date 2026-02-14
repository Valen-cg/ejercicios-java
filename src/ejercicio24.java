import javax.swing.JOptionPane;
public class ejercicio24
{
    public static void main(String[] args)
    {
        /*Ejercicio 24: El director de una escuela está organizando un viaje de estudios, 
        y requiere determinar cuánto debe cobrar a cada alumno y cuánto debe pagar 
        a la compañía de viajes por el servicio. La forma de cobrar es la siguiente: 
        si son 100 alumnos o más, el costo por cada alumno es de 65 euros; 
        de 50 a 99 alumnos, el costo es de 70 euros, de 30 a 49, de 95 euros,
        y si son menos de 30, el costo de la renta del autobús es de 4000 euros, sin importar el número de alumnos.
        Realice un algoritmo que permita determinar el pago a la compañía de autobuses y lo que debe pagar cada alumno por el viaje.*/

        String alumnos = JOptionPane.showInputDialog("Ingrese la cantidad de alumnos que irán al viaje");
        float pagar;
        float total;
        int alumnosInt = Integer.parseInt(alumnos);
        if (alumnosInt >= 100)
        {
            pagar = 65;
            total = alumnosInt * 65;
            JOptionPane.showMessageDialog(null, "El total a pagar es: " + total);
        } else {
            if (alumnosInt >= 50)
            {
                pagar = 70;
                total = alumnosInt * 70;
                JOptionPane.showMessageDialog(null, "El total a pagar es: " + total + " euros");
            } else {
                if (alumnosInt >= 30)
                {
                    pagar = 95;
                    total = alumnosInt * 95;
                    JOptionPane.showMessageDialog(null, "El total a pagar es: " + total + " euros");
                } else {
                    total = 4000;
                    pagar = 4000 / alumnosInt;
                    JOptionPane.showMessageDialog(null, "Cada alumno debe pagar: " + pagar + " euros");
                }
            }
        }
    }
}