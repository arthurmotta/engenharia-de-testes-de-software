package org.example.CalculoIMC;

import java.util.Scanner;

public class CalculoIMC {
    private static boolean validarEntrada(String s) {
        return s != null && !s.isEmpty();
    }

    private static String normalizar(String s) {
        s = s.trim().toLowerCase();
        s = s.replace(",", ".");
        s = s.replace(" ", "").replace("\t", "");
        s = s.replaceAll("(kgs|kg)$", "");
        s = s.replaceAll("(m)$", "");

        return s;
    }

    private static double parsearParaDouble(String s) {
        if (s.indexOf('e') >= 0 || s.indexOf('E') >= 0) {
            throw new IllegalArgumentException("Formato inválido: não use notação científica.");
        }

        try {
            double v = Double.parseDouble(s);
            if (!Double.isFinite(v)) {
                throw new IllegalArgumentException("Valor numérico inválido.");
            }
            return v;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Formato numérico inválido. Use dígitos e decimal com vírgula ou ponto.");
        }
    }

    private static boolean validarLimites(double valor, double min, double max) {
        return !(valor < min || valor > max);
    }

    private static double lerValor(Scanner sc, String prompt, double min, double max) {
        while (true) {
            System.out.printf("%n%s%n", prompt);
            String entrada = sc.nextLine();

            if (!validarEntrada(entrada)) {
                System.out.println("A entrada não pode estar vazia.");
                continue;
            }

            String normalizado = normalizar(entrada);

            double valor;
            try {
                valor = parsearParaDouble(normalizado);
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
                continue;
            }

            if (!validarLimites(valor, min, max)) {
                System.out.printf("Valor fora do intervalo permitido (%.2f a %.2f). Tente novamente.%n", min, max);
                continue;
            }

            return valor;
        }
    }

    public static double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }

    public static String classificarIMC(double imc) {
        if (imc < 16.0) {
            return "Magreza grave";
        } else if (imc >= 16.0 && imc < 17.0) {
            return "Magreza moderada";
        } else if (imc >= 17.0 && imc < 18.5) {
            return "Magreza leve";
        } else if (imc >= 18.5 && imc < 25.0) {
            return "Saudável";
        } else if (imc >= 25.0 && imc < 30.0) {
            return "Sobrepeso";
        } else if (imc >= 30.0 && imc < 35.0) {
            return "Obesidade Grau I";
        } else if (imc >= 35.0 && imc < 40.0) {
            return "Obesidade Grau II";
        } else if (imc >= 40.0) {
            return "Obesidade Grau III";
        } else {
            return "Erro inesperado.";
        }
    }


    public static void programaIMC(String versao) {
        Scanner sc = new Scanner(System.in);
        double imc;

        System.out.println("===========================");
        System.out.printf("Cálculo do IMC - Versão %s%n", versao);
        System.out.println("===========================");

        double pesoParseado = lerValor(
                sc,
                "Insira o seu peso em quilogramas (ex.: 70.5 ou 70,5):",
                1.0,
                650.0);

        double alturaParseada = lerValor(
                sc,
                "Insira a sua altura em metros (ex.: 1.75 ou 1,75):",
                0.25,
                2.5);

        imc = calcularIMC(pesoParseado, alturaParseada);

        System.out.printf("%nSeu índice de massa corporal é: %.2f kg/m²%n", imc);
        System.out.printf("Classificação: %s.%n", classificarIMC(imc));

        sc.close();
    }
}