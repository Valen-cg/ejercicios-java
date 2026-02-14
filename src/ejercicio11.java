import javax.swing.JOptionPane;
public class ejercicio11
{
   public static void main(String[] args)
   {
    /*Ejercicio 11: Pide al usuario dos pares de números x1,y2 y x2,y2, que representen dos 
    puntos en el plano. Calcula y muestra la distancia entre ellos.*/

     double x1 = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese x1: "));
     double y1 = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese y1: "));
     double x2 = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese x2: "));
     double y2 = Double.parseDouble(JOptionPane.showInputDialog(null, "ingrese y2: "));
     double distancia = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
     JOptionPane.showInternalMessageDialog(null, "la distancia entr los puntos es: " + String.format("%.2f", distancia));
    }
}