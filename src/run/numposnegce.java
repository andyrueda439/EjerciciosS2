package run;
//Pide un número e indica si es positivo, negativo o igual a cero.
import javax.swing.JOptionPane;
public class numposnegce {
    public static void main(String[] args) {
        String lectura = JOptionPane.showInputDialog("Escriba un número:");

        double numero = Double.parseDouble(lectura);

        if (numero > 0) {
            JOptionPane.showMessageDialog(null, "El número " + numero + " es POSITIVO.", "Resultado", JOptionPane.INFORMATION_MESSAGE);
        }
        else if (numero < 0) {
            JOptionPane.showMessageDialog(null, "El número " + numero + " es NEGATIVO.", "Resultado", JOptionPane.WARNING_MESSAGE);
        }
        else {
            JOptionPane.showMessageDialog(null, "El número es CERO.", "Resultado", JOptionPane.QUESTION_MESSAGE);
        }
    }
}
