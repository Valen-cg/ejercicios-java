import javax.swing.JOptionPane;
public class Rectangulo2
{
    /*Ejercicio 2: Clase Rectángulo 
    Diseñe una clase "Rectangulo" que represente un rectángulo geométrico.
    Atributos: 
    - Ancho 
    - Alto 
    Métodos: 
    - Calcular el área. 
    - Calcular el perímetro. 
    Cree uno o más objetos y muestre los resultados.*/

    //Atributos
    private float ancho;
    private float alto;
    //Método constructor
    public Rectangulo2(float ancho, float alto)
    {
        this.ancho = ancho;
        this.alto = alto;
    }
    //Métodos
    public float calcularArea()
    {
        return ancho * alto;
    }
    public float calcularPerimetro()
    {
        return (ancho + alto) * 2;
    }
    public static void main(String[] args)
    {
        String ancho = JOptionPane.showInputDialog("Ingrese la medida del ancho");
        String alto = JOptionPane.showInputDialog("Ingrese la medida del alto");
        float anchoFloat = Float.parseFloat(ancho);
        float altoFloat = Float.parseFloat(alto);
        Rectangulo2 rectangulo = new Rectangulo2(anchoFloat, altoFloat);
        JOptionPane.showMessageDialog(null, 
        "El área del rectángulo es: " + rectangulo.calcularArea() + 
        "\nEl perímetro del rectángulo es: " + rectangulo.calcularPerimetro());
    }
}