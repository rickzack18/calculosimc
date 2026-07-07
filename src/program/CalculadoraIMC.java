package program;

import java.util.Locale;
import java.util.Scanner;

public class CalculadoraIMC {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);


        System.out.println("INFORME O PESO DO USUARIO");
        double peso = sc.nextDouble();

        System.out.println("INFORME A ALTURA DO USUARIO");
        double altura = sc.nextDouble();

        double imc = peso / (altura * altura);

        System.out.printf("O IMC Calculado é %.2f\n: ", +imc);

        if (imc < 18.5) {
            System.out.println("Usuario abaixo do peso");


        } else if (imc >= 18.6 && imc < 24.9) {
            System.out.println("Usuario esta no peso ideal, Parabens!");


        } else if (imc >= 25.0 && imc <= 29.9) {
            System.out.println("Atenção, usuario acima do peso.");

        } else if (imc >= 30 && imc <= 34.9) {
            System.out.println("Usuario com obesidade grau I.");

        } else if (imc >= 35.0 && imc <= 39.0) {
            System.out.println("Usuario com obesidade grau II atenção.");

        } else {

            System.out.println("Usuario com obesidade grau III morbida.");
        }

    }
}
