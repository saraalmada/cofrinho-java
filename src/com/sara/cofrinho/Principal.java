package com.sara.cofrinho;

import java.util.Scanner;

import com.sara.cofrinho.moeda.Dolar;
import com.sara.cofrinho.moeda.Euro;
import com.sara.cofrinho.moeda.Real;

public class Principal {

	public static void main(String[] args) {
		
		Scanner leitor = new Scanner(System.in);
		
        Cofrinho cofrinho = new Cofrinho();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\nCOFRINHO");
            System.out.println("1 - Adicionar moeda");
            System.out.println("2 - Remover moeda");
            System.out.println("3 - Listar moedas");
            System.out.println("4 - Calcular total convertido para Real");
            System.out.println("0 - Encerrar");
            System.out.print("Escolha uma opção: ");

            opcao = leitor.nextInt();

            switch (opcao) {
                case 1:
                	System.out.println("-------------------------------------------");
                	System.out.println("Escolha Moeda:");
                	System.out.println("1 - Real");
                	System.out.println("2 - Dólar");
                    System.out.println("3 - Euro");
                    
                    int tipoAdicionar = leitor.nextInt();
                    
                    System.out.print("Digite o valor: ");
                    double valorAdicionar = leitor.nextDouble();

                    if (tipoAdicionar == 1) {
                    	cofrinho.adicionar(new Real(valorAdicionar));
                    } else if (tipoAdicionar == 2) {
                    	cofrinho.adicionar(new Dolar(valorAdicionar));
                    } else if (tipoAdicionar == 3) {
                    	cofrinho.adicionar(new Euro(valorAdicionar));
                    } else {
                    	System.out.println("Opção inválida!");
                    }
                    break;

                case 2:
                	System.out.println("-------------------------------------------");
                	System.out.println("Escolha Moeda:");
                	System.out.println("1 - Real");
                	System.out.println("2 - Dólar");
                    System.out.println("3 - Euro");
                    
                    int tipoRemover = leitor.nextInt();
                    
                    System.out.print("Valor: ");
                    double valorRemover = leitor.nextDouble();

                    if (tipoRemover == 1) {
                    	cofrinho.remover(new Real(valorRemover));
                    } else if (tipoRemover == 2) {
                    	cofrinho.remover(new Dolar(valorRemover));
                    } else if (tipoRemover == 3) {
                    	cofrinho.remover(new Euro(valorRemover));
                    } else {
                    	System.out.println("Operação cancelada!");
                    }
                    break;

                case 3:
                	cofrinho.listagemMoedas();
                    break;

                case 4:
                	System.out.println("-------------------------------------------");
                    System.out.println("Total convertido: R$ " + cofrinho.totalConvertido());
                    break;

                case 0:
                	System.out.println("-------------------------------------------");
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        leitor.close();
    }
}
