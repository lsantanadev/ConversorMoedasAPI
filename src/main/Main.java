package main;

import model.Moeda;
import service.ConsultaMoeda;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ConsultaMoeda consulta = new ConsultaMoeda();
        int opcao = 0;

        String menu = """
                *************************************************
                Seja bem-vindo/a ao Conversor de Moedas!
                
                1) Dólar (USD) para Real brasileiro (BRL)
                2) Real brasileiro (BRL) para Dólar (USD)
                3) Euro (EUR) para Real brasileiro (BRL)
                4) Real brasileiro (BRL) para Euro (EUR)
                5) Sair
                
                Escolha uma opção válida:
                *************************************************
                """;

        while (true) {
            System.out.println(menu);
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 5) {
                System.out.println("Saindo do conversor");
                break;
            }

            if (opcao >= 1 && opcao <= 4) {
                System.out.println("Digite o valor a ser convertido: ");
                double valor = sc.nextDouble();
                sc.nextLine();

                Moeda resultado = null;

                try {
                    switch (opcao) {

                        case 1 -> resultado = consulta.conversao("USD", "BRL", valor);
                        case 2 -> resultado = consulta.conversao("BRL", "USD", valor);
                        case 3 -> resultado = consulta.conversao("EUR", "BRL", valor);
                        case 4 -> resultado = consulta.conversao("BRL", "EUR", valor);
                    }

                    if (resultado != null) {
                        System.out.printf("Valor convertido: %.2f %s%n", resultado.conversion_result(), resultado.target_code());
                    }
                } catch (RuntimeException e) {
                    System.err.println(e.getMessage());
                }
            } else {
                System.out.println("Opção inválida, tente novamente...");
            }
        }
    }
}
