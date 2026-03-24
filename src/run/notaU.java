package run;
//Un estudiante universitario ingresa sus 3 notas. Determina si aprueba (≥ 70) o reprueba.
import javax.swing.JOptionPane;
public class notaU {
    public static void main(String[] args) {

        double n1 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota 1:"));
        double n2 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota 2:"));
        double n3 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota 3:"));

        double promedio = (n1 + n2 + n3) / 3;

        String estado;
        if (promedio >= 70) {
            estado = "Aprobado";
        } else {
            estado = "Reprobado";
        }

        JOptionPane.showMessageDialog(null, "Promedio final: " + String.format("%.2f", promedio) + "\nEstado: " + estado);
    }
}
