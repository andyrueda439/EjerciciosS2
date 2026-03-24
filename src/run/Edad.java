package run;

import javax.swing.*;

//Pide la edad de una persona y muestra si es mayor o menor de edad (≥ 18).
public class Edad {
    public static void main(String[] args) {
        int edad;

        edad = Integer.parseInt(JOptionPane.showInputDialog(null, "Dime tu edad: "));
        if(edad >= 18){
            JOptionPane.showMessageDialog(null,"Tu eres mayor de edad");
        } else {
            JOptionPane.showMessageDialog(null, "Eres menor de edad");
        }
    }
}
