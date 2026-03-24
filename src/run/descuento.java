package run;
import javax.swing.JOptionPane;
//Si el total de compra es mayor a 1000 córdobas, aplica un 10% de descuento; si no, no aplica descuento.
public class descuento {
    public static void main(String[] args) {
        String lectura = JOptionPane.showInputDialog("Ingrese el total de la compra en córdobas:");

        double total = Double.parseDouble(lectura);
        double precioFinal;
        String mensaje;

        if (total > 1000) {
            double descuento = total * 0.10;
            precioFinal = total - descuento;
            mensaje = "¡Felicidades! Aplica descuento del 10%.\n" +
                    "Descuento: C$ " + descuento + "\n" +
                    "Total a pagar: C$ " + precioFinal;
        } else {
            precioFinal = total;
            mensaje = "No aplica descuento.\nTotal a pagar: C$ " + precioFinal;
        }
        JOptionPane.showMessageDialog(null, mensaje);
    }
}
