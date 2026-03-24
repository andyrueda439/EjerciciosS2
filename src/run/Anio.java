package run;

import javax.swing.*;

//Solicita un año y determina si es bisiesto o no
public class Anio {
    public static void main(String[] args) {
        int anio;

        anio = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa el numero de dias del año que desea conocer si es bisiesto o no"));
        if((anio % 4 == 0 && anio % 100 != 0) || (anio % 366 == 0)){
            JOptionPane.showMessageDialog(null, "Es Bisiesto");
        }
        else{
            JOptionPane.showMessageDialog(null, "No es Bisiesto");
        }

    }
}
