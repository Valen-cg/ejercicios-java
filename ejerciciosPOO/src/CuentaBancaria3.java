public class CuentaBancaria3
{

  //Atributos
  private String numeroCuenta;
  private String nombreTitular;
  private double saldo;

  //Constructor
  public CuentaBancaria3(String numeroCuenta, String nombreTitular, double saldo) {
     this.numeroCuenta = numeroCuenta;
     this.nombreTitular = nombreTitular;
     this.saldo = saldo;
    }
   
    //Metodos
    //consignar dinero
  public void consignar(double monto) {
        if (monto > 0) {
         saldo += monto;
         System.out.println("Consignación exitosa. Nuevo saldo: " + saldo);
        } 
        else {
         System.out.println("Monto inválido para consignar.");
        }
    }

    //retirar dinero
    public void retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
         saldo -= monto;
         System.out.println("Retiro exitoso. Nuevo saldo: " + saldo);
        } 
        else {
         System.out.println("Monto inválido para retirar o saldo insuficiente.");
        }
    }

    //consultar saldo
    public void consultarSaldo() {
        System.out.println("Saldo actual: " + saldo);
    }

    //getters
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public double getSaldo() {
        return saldo;
    }

    //setters
    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    //Metodo principal
    public static void main(String[] args) {
        CuentaBancaria3 cuenta = new CuentaBancaria3("123456789", "Juan Pérez", 100000.0);

        System.out.println("Número de cuenta: " + cuenta.getNumeroCuenta());
        System.out.println("Titular: " + cuenta.getNombreTitular());
        cuenta.consultarSaldo(); // Saldo actual: 100000.0
        cuenta.consignar(500.0); // Consignación exitosa. Nuevo saldo: 100500.0
        cuenta.retirar(200.0); // Retiro exitoso. Nuevo saldo: 100300.0
        cuenta.consultarSaldo(); // Saldo actual: 100300.0
    }
}