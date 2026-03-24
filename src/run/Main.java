package run;
//Si un trabajador gana menos de 8000 córdobas, recibe un bono de 500; si gana más, no recibe bono.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite el salario: ");
        double salario = sc.nextDouble();

        if (salario < 8000) {
            System.out.println("Recibe bono de 500");
        } else {
            System.out.println("No recibe bono");
        }
    }
}