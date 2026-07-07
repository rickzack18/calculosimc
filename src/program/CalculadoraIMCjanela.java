package program;

import javax.swing.JOptionPane;
import java.util.Locale;
import java.util.Scanner;

public class CalculadoraIMCjanela {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        double peso = Double.parseDouble(JOptionPane.showInputDialog("INFORME O PESO DO USUARIO"));


        double altura = Double.parseDouble(JOptionPane.showInputDialog("INFORME A ALTURA DO USUARIO"));

        double imc = peso / (altura * altura);
        String formatado = String.format("%.2f", imc);

        if (imc < 18.5) {
            JOptionPane.showMessageDialog(null, "O IMC do Usuario é " + formatado + "Usuario abaixo do peso");


        } else if (imc >= 18.6 && imc < 24.9) {
            JOptionPane.showMessageDialog(null, "O IMC do Usuario é " + formatado + "Usuario esta no peso ideal, parabens!");


        } else if (imc >= 25.0 && imc <= 29.9) {
            JOptionPane.showMessageDialog(null, "O IMC do Usuario é " + formatado + "Usuario acima do peso, atenção!");

        } else if (imc >= 30 && imc <= 34.9) {
            JOptionPane.showMessageDialog(null, "O IMC do Usuario é " + formatado + "Usuario com obesidade grau I");

        } else if (imc >= 35.0 && imc <= 39.0) {
            JOptionPane.showMessageDialog(null, "O IMC do Usuario é " + formatado + "Usuario com obesidade grau II");

        } else {

            JOptionPane.showMessageDialog(null, "O IMC do Usuario é " + formatado + "Usuario com obesidade grau III");
        }


    }
}