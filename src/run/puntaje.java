package run;
import javax.swing.JOptionPane;
//Dado un puntaje (0–100), clasifica: 90–100 Excelente, 70–89 Bueno, 60–69 Regular, <60 Deficiente.
public class puntaje {
    public static void main(String[] args) {
        int puntaje;
        String categoria;

        puntaje = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa tu puntaje"));

        if (puntaje >= 90 && puntaje <= 100) {
            categoria = "Excelente";
        } else if (puntaje >= 70) {
            categoria = "Bueno";
        } else if (puntaje >= 60) {
            categoria = "Regular";
        } else if (puntaje >= 0 && puntaje < 60) {
            categoria = "Deficiente";
        } else {
            categoria = "Puntaje no válido ⚠";
        }

        JOptionPane.showMessageDialog(null, "El puntaje " + puntaje + " se clasifica como: " + categoria);
    }
}
