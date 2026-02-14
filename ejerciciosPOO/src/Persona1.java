public class Persona1
{

  //Atributos
    private String nombre; 
    private String apellido;
    private int id;
    private String nacimiento;
    private String pais;
    private char genero;
   
    //Método constructor
     public Persona1(String nombre, String apellido, int id, String nacimiento, String pais, char genero) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = id;
        this.nacimiento = nacimiento;
        this.pais = pais;
        this.genero = genero;
    }

    //Método    
    public void mostrarInformacion() {
        System.out.println("El nombre de la persona es: " + this.nombre);
        System.out.println("El apellido es: " + this.apellido);
        System.out.println("El número de identificación es: " + this.id);
        System.out.println("El año de nacimiento es: " + this.nacimiento);
        System.out.println("El país de nacimiento es: " + this.pais);
        System.out.println("El género es: " + this.genero);
    }

    public static void main(String[] args) {
        Persona1 Sara = new Persona1("Sara", "Suarez", 1028367, "2005", "USA", 'M');
        Persona1 Juan = new Persona1 ("Juan", " García",  1078945, "2003", "Chile", 'H');

        Sara.mostrarInformacion();
        Juan.mostrarInformacion();
    }
}