import javax.swing.JOptionPane;
public class ejercicio30
{
    public static void main(String[] args)
    {
        /*Ejercicio 30: Realizar un algoritmo que pida números (se pedirá 
        por teclado la cantidad de números a introducir). El programa debe 
        informar de cuantos números introducidos son mayores que 0, menores 
        que 0 e iguales a 0.*/

        int mayores = 0;
        int menores = 0;
        int iguales = 0;
        String cantidad = JOptionPane.showInputDialog("Ingrese la cantidad de números");
        int cantidadInt = Integer.parseInt(cantidad);
        for (int i = 0; i < cantidadInt; i++)
        {
            String numero = JOptionPane.showInputDialog("Ingrese el número");
            int numeroInt = Integer.parseInt(numero);
            if (numeroInt > 0)
            {
                mayores++;
            } else {
                if (numeroInt < 0)
                {
                    menores++;
                } else {
                    iguales++;
                }
            }
        }            
        JOptionPane.showMessageDialog(null, "Mayores que 0: " + mayores +
        "\nMenores que 0: " + menores + "\nIguales a 0: " + iguales);
    }
}