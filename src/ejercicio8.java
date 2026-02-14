import javax.swing.JOptionPane;
public class ejercicio8
{
    public static void main(String[] args)
    {
        /*Ejercicio 8: Un vendedor recibe un sueldo base mas un 10% extra por comisión de 
        sus ventas, el vendedor desea saber cuanto dinero obtendrá por concepto de 
        comisiones por las tres ventas que realiza en el mes y el total que recibirá en el mes 
        tomando en cuenta su sueldo base y comisiones.*/

        String sueldo = JOptionPane.showInputDialog("Ingrese el sueldo base");
        String venta1 = JOptionPane.showInputDialog("Ingrese el valor de la primera venta");
        String venta2 = JOptionPane.showInputDialog("Ingrese el valor de la segunda venta");
        String venta3 = JOptionPane.showInputDialog("Ingrese el valor de la tercera venta");
        float sueldoFloat = Float.parseFloat(sueldo);
        float venta1Float = Float.parseFloat(venta1);
        float venta2Float = Float.parseFloat(venta2);
        float venta3Float = Float.parseFloat(venta3);
        JOptionPane.showMessageDialog(null, 
        "El dinero que gana por concepto de comisiones es: " + ((venta1Float * 0.10) 
        + (venta2Float * 0.10) + (venta3Float * 0.10)) + "\nEl dinero ganado en total es: " 
        + (sueldoFloat + ((venta1Float * 0.10) + (venta2Float * 0.10) + (venta3Float * 0.10))));
    }
}