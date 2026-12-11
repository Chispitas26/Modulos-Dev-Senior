import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args)  {

        //entrada de datos por ventana emergente
        String nombre = JOptionPane.showInputDialog("Digite el nombre");
        int edad = Integer.parseInt(JOptionPane.showInputDialog("Digite la edad"));
        float estatura = Float.parseFloat(JOptionPane.showInputDialog("Digite la estatura"));
        double sueldo = Double.parseDouble(JOptionPane.showInputDialog("Digite el sueldo"));
        char letra = JOptionPane.showInputDialog("Digite la letra").charAt(0);

        
        //salida de datos por ventana

        JOptionPane.showMessageDialog(null, 
            "El nombre es: " + nombre + "\n" +
            "La edad es: " + edad + " años" + "\n" +
            "La estatura es: " + estatura + " m" + "\n" +
            "El sueldo es: $ " + sueldo + "\n" +
            "La letra es: " + letra

        );
        




    }
}
