import java.util.Scanner;
public class ejercicio23
{
    public static void main(String[] args)
    {
        /*Ejercicio 23: La asociación de vinicultores tiene como política 
        fijar un precio inicial al kilo de uva, la cual se clasifica en tipos 
        A y B, y además en tamaños 1 y 2. Cuando se realiza la venta del producto, 
        ésta es de un solo tipo y tamaño, se requiere determinar cuánto recibirá 
        un productor por la uva que entrega en un embarque, considerando lo siguiente: 
        Si es de tipo A, se le cargan 20 céntimos al precio inicial cuando es de 
        tamaño 1; y 30 céntimos si es de tamaño 2. 
        Si es de tipo B, se rebajan 30 céntimos cuando es de tamaño 1, y 50 
        céntimos cuando es de tamaño 2. 
        Realice un algoritmo para determinar la ganancia obtenida.*/
        
        Scanner scanner = new Scanner(System.in);
        double precioInicial, precioFinal, ganancia;
        int kilos, tamaño;
        char tipo;
        System.out.println("Ingrese el precio inicial por kilo de uva:");
        precioInicial = scanner.nextDouble();
        System.out.println("ingrese los kilos de uva:");
        kilos = scanner.nextInt();
        System.out.println("Ingrese el tipo de uva (A o B):");
        tipo = scanner.next().charAt(0);
        System.out.println("Ingrese el tamaño de la uva (1 o 2):");
        tamaño = scanner.nextInt();
        precioFinal = precioInicial; // Inicializamos el precio final con el precio inicial
        switch (tipo)
        {
        case 'A':
            if(tamaño == 1)
            {
                precioFinal = precioInicial + 0.20;
            }
            else {
                if(tamaño == 2)
                {
                    precioFinal = precioInicial + 0.30;
                }
                else {
                    System.out.println("tamaño invalido");
                }
            }
            break;
        case 'B':
            if(tamaño == 1)
            {
                precioFinal = precioInicial - 0.30;
            }
            else {
                if(tamaño == 2)
                {
                    precioFinal = precioInicial - 0.50;
                }
                else {
                    System.out.println("tamaño invalido");
                }
            }
            break;
        default:
            System.out.println("Tipo de uva invalido");
            break;
        }
        ganancia = precioFinal * kilos;
        System.out.println("El precio final por kilo es: " + precioFinal);
        System.out.println("La ganancia total es: " + ganancia);
        scanner.close();
    }
}