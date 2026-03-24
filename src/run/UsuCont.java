package run;
//Pide usuario y contraseña. Si coinciden con valores predefinidos, muestra 'Acceso permitido', de lo contrario 'Acceso denegado'
import javax.swing.JOptionPane;
public class UsuCont {
    public static void main(String[] args) {
        String usuarioCorrecto = "admin";
        String claveCorrecta = "12345";

        String user = JOptionPane.showInputDialog("Ingrese su nombre de usuario:");
        String pass = JOptionPane.showInputDialog("Ingrese su contraseña:");

        // (observacion) se usa .equals() porque == compararía la dirección de memoria, no el texto
        if (user.equals(usuarioCorrecto) && pass.equals(claveCorrecta)) {
            JOptionPane.showMessageDialog(null, "Acceso permitido. ¡Bienvenido!");
        } else {
            JOptionPane.showMessageDialog(null, "Acceso denegado. Usuario o clave incorrectos.", "Error de Sistema", JOptionPane.ERROR_MESSAGE);
        }
    }
}
