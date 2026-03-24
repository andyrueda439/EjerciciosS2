package run;

import javax.swing.*;
//Solicita dos números e indica cuál es mayor o si son iguales.
public class MayorMenor {
    public static void main(String[] args) {
        int numero1;
        int numero2;

        numero1 = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el primer numero"));
        numero2 = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese su segundo numero"));

        if(numero1 > numero2){
            JOptionPane.showMessageDialog(null, "El primer numero " + numero1 + " es mayor que " + numero2 );
        } else if (numero2 > numero1) {
            JOptionPane.showMessageDialog(null,"El segundo numero, "+ numero2 + " ,es mayor que " + numero1 );
        }
        else{
            JOptionPane.showMessageDialog(null,"El numero " +numero1+ " es igual a " +numero2);
        }
    }
}
