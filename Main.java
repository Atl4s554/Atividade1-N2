// Importa as classes de todos os pacotes necessários
import exformas.*;
import exinstrumentos.*;
import exveiculos.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int escolha = -1;

        while (escolha != 0) {
            // While que mantem o sistema aberto
            System.out.println("\n===== MENU DE EXERCÍCIOS =====");
            System.out.println("1: Exercício 1 - Formas Geométricas");
            System.out.println("2: Exercício 2 - Instrumentos Musicais");
            System.out.println("3: Exercício 3 - Veículos e Pedágio");
            System.out.println("0: Sair");
            System.out.print("Escolha uma opção: ");

            // Tratamento para garantir que a entrada é um número
            if (scanner.hasNextInt()) {
                escolha = scanner.nextInt();
            } else {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.next(); // Limpa o buffer do scanner
                continue;
            }

            // Switch case para executar o exercício escolhido
            switch (escolha) {
                case 1:
                    executarExercicioFormas();
                    break;
                case 2:
                    executarExercicioInstrumentos();
                    break;
                case 3:
                    executarExercicioVeiculos();
                    break;
                case 0:
                    System.out.println("Saindo do programa...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }
        }
        scanner.close();
    }

    public static void executarExercicioFormas() {
        // Classe que executa a acao do exercicio de FORMAS
        System.out.println("\n--- Executando Exercício 1: Formas ---");
        List<FormaGeometrica> formas = new ArrayList<>();
        formas.add(new Circulo());
        formas.add(new Retangulo());
        formas.add(new Circulo());

        for (FormaGeometrica forma : formas) {
            forma.desenhar();
        }
    }

    public static void executarExercicioInstrumentos() {
        // Classe que executa a acao do exercicio de INSTRUMENTOS
        System.out.println("\n--- Executando Exercício 2: Instrumentos ---");
        Orquestra minhaOrquestra = new Orquestra();
        minhaOrquestra.adicionarInstrumento(new Violao());
        minhaOrquestra.adicionarInstrumento(new Piano());
        minhaOrquestra.adicionarInstrumento(new Bateria());
        minhaOrquestra.apresentar();
    }

    public static void executarExercicioVeiculos() {
        // Classe que executa a acao do exercicio de VEICULOS
        System.out.println("\n--- Executando Exercício 3: Veículos ---");
        List<Veiculo> filaPedagio = new ArrayList<>();
        filaPedagio.add(new Carro());
        filaPedagio.add(new Moto());
        filaPedagio.add(new Caminhao(2));
        filaPedagio.add(new Carro());
        filaPedagio.add(new Caminhao(6));

        double totalArrecadado = 0.0;
        System.out.println("--- Operação do Pedágio ---");

        for (Veiculo veiculo : filaPedagio) {
            double valor = veiculo.calcularPedagio();
            totalArrecadado += valor;
            System.out.printf("Um(a) %s passou. Valor: R$ %.2f\n",
                    veiculo.getClass().getSimpleName(), valor);
        }
        System.out.println("---------------------------------");
        System.out.printf("Total arrecadado no pedágio: R$ %.2f\n", totalArrecadado);
    }
}