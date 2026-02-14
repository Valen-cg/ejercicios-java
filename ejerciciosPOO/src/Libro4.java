import javax.swing.JOptionPane;
public class Libro4
{
    /*Ejercicio 4: Clase Libro 
    Diseñe una clase "Libro" con los atributos: 
    - Título 
    - Autor 
    - Año de publicación 
    Métodos: 
    - Mostrar información del libro. 
    - Modificar el año de publicación. 
    Cree uno o más objetos y utilice sus métodos.*/

    //Atributos
    private String titulo;
    private String autor;
    private int yearPublicacion;
    //Método constructor
    public Libro4(String titulo, String autor, int yearPublicacion)
    {
        this.titulo = titulo;
        this.autor = autor;
        this.yearPublicacion = yearPublicacion;
    }
    //Métodos
    public String mostrarInformacion()
    {
        return "Título: " + titulo + "\nAutor: " + autor + "\nAño de publicación: " + yearPublicacion;
    }
    public void modificarYear(int nuevoYear)
    {
        this.yearPublicacion = nuevoYear;
    }
    public static void main(String[] args)
    {
        String titulo = JOptionPane.showInputDialog("Ingrese el título del libro:");
        String autor = JOptionPane.showInputDialog("Ingrese el autor del libro:");
        String year = JOptionPane.showInputDialog("Ingrese el año de publicación del libro:");
        int yearInt = Integer.parseInt(year);
        Libro4 libro = new Libro4(titulo, autor, yearInt);
        JOptionPane.showMessageDialog(null, libro.mostrarInformacion());
        String nuevoYear = JOptionPane.showInputDialog("Ingrese el año modificado");
        int nuevoYearInt = Integer.parseInt(nuevoYear);
        libro.modificarYear(nuevoYearInt);
        JOptionPane.showMessageDialog(null, "Información nueva: \n" 
        + libro.mostrarInformacion());
    }
}