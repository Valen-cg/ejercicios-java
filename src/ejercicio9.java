import javax.swing.JOptionPane;
public class ejercicio9
{
   public static void main(String[] args) throws Exception
   {
        /*Ejercicio 9: Una tienda ofrece un descuento del 15% sobre el total de la compra 
        y un cliente desea saber cuanto deberá pagar finalmente por su compra.*/
        
        String compraString = JOptionPane.showInputDialog("Ingrese el total de la compra");
        double totalCompra = Double.parseDouble(compraString);
        double descuento = (totalCompra * 0.15);
        double totalPagar = (totalCompra - descuento);
        JOptionPane.showInternalMessageDialog(null, "El descuento del 15% es: " + descuento + "\nEl total a pagar es: $" + totalPagar);
    }
}