import javax.swing.JOptionPane;

public class App {

    // Valores fijos
    static double DEFENSA_BASE = 189;
    static double VIDA_BASE = 1089;

    public static void main(String[] args) {

        double defensaIngresada = Double.parseDouble(
                JOptionPane.showInputDialog("Ingrese la Defensa:")
        );

        double vidaIngresada = Double.parseDouble(
                JOptionPane.showInputDialog("Ingrese la Vida:")
        );

        // Sacar el 28%
        double defensa28 = defensaIngresada * 0.28;
        double vida28 = vidaIngresada * 0.28;

        // Comparar contra los valores base
        double defensaTotal = (defensa28 / DEFENSA_BASE) * 100;
        double vidaTotal = (vida28 / VIDA_BASE) * 100;

        // Mostrar resultados en ventana emergente
        JOptionPane.showMessageDialog(
                null,
                "Resultados:\n\n" +
                "El 28% de la defensa equivale al: " + String.format("%.2f", defensaTotal) + "% de 189\n" +
                "El 28% de la vida equivale al: " + String.format("%.2f", vidaTotal) + "% de 1089",
                "Cálculo de Porcentajes",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}