package run;

import javax.swing.*;

public class ParImpar {
    public static void main(String[] args) {
        int numero;

        numero = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un numero"));
        if(numero % 2 == 0){
            JOptionPane.showMessageDialog(null, "El numero " + numero + " es par");
        }
        else{
            JOptionPane.showMessageDialog(null, "El numero " + numero + " es impar");
        }
    }
}
