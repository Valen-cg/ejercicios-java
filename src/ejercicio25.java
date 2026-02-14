import java.util.Scanner;
public class ejercicio25
{
   public static void main(String[] args)
   {
        /*Ejercicio 25: La política de cobro de una compañía telefónica es: 
        cuando se realiza una llamada, el cobro es por el tiempo que ésta dura, 
        de tal forma que los primeros cinco minutos cuestan 1 euro, los 
        siguientes tres, 80 céntimos, los siguientes dos minutos, 70 céntimos, 
        y a partir del décimo minuto, 50 céntimos. Además, se carga un impuesto 
        de 3 % cuando es domingo, y si es otro día, en turno de mañana, 15 %, 
        y en turno de tarde, 10 %. Realice un algoritmo para determinar cuánto debe 
        pagar por cada concepto una persona que realiza una llamada.*/
        
        Scanner scanner = new Scanner(System.in);
        int minutos, dia, turno;
        double costo = 0, impuesto = 0, total;
        System.out.println("ingrese la duracion de la llamada en minutos:");
        minutos = scanner.nextInt();
        if(minutos <= 5)
        {
            costo = 1.0;
        }
        else if(minutos > 5 && minutos <= 8)
        {
            costo = 0.80;
        }
        else if(minutos > 8 && minutos <= 10)
        {
            costo = 0.50;
        }
        else {
            costo = 1.0 + 0.8 + 0.7 + (minutos - 10) * 0.2;
        }
        System.out.println("Ingrese el dia:");
        System.out.println("1. Domingo");
        System.out.println("2. otro dia");
        dia = scanner.nextInt();
        switch (dia)
        {
            case 1:
                impuesto = costo * 0.03;
                break;
            case 2:
                System.out.println("Ingrese el turno:");
                System.out.println("1. Mañana");
                System.out. println("2. Tarde");
                turno = scanner.nextInt();
            switch (turno)
            {
                case 1:
                    impuesto = costo * 0.15;
                    break;

                case 2:
                    impuesto = costo * 0.10;
                    break;

                default:
                    System.out.println("Turno incorrecto");
                    break;
            }
             break; 
        default:
            System.out.println("Dia incorrecto");
            break;
        }
        total = costo + impuesto;
        System.out.println("El costo de la llamada es: " + String.format("%.1f", costo) + " Euros");  
        System.out.println("El impuesto es: " + String.format("%.1f", impuesto) + " Euros");
        System.out.println("El costo total de la llamada es: " + String.format("%.1f", total) + " Euros");
        scanner.close();
    }
}