/**
 * Banco de Dados Simulado - Produtos
 *
 * Objetivo:
 *   Criar um programa em Java que simule um banco de dados de produtos,
 *   utilizando um índice (árvore) para realizar buscas rápidas.
 *
 * Descrição:
 *   O sistema representa:
 *     - Uma tabela de produtos (dados)
 *     - Um índice em árvore (para busca eficiente por código)
 *
 * Requisitos:
 *   Produto deve conter:
 *     - código (int)
 *     - nome (String)
 *     - preço (double)
 *
 * Funcionalidades:
 *   1. Listar produtos
 *   2. Buscar produto pelo código usando o índice
 *      - Mostrar o caminho da busca
 *   3. Simular consulta SQL
 *      - Ex: SELECT * FROM produtos WHERE codigo = 200
 *   4. Exibir resultado
 *      - Mostrar produto ou mensagem "não encontrado"
 *   5. Menu no console
 *      - 1 Listar
 *      - 2 Buscar
 *      - 0 Sair
 */

package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProdutosDb produtosDb = new ProdutosDb();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\nOpções: ");
            System.out.println("1 - Listar produtos");
            System.out.println("2 - Buscar produto");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    produtosDb.listarProdutos();
                    break;
                case 2:
                    System.out.print("Digite o código do produto: ");
                    int codigo = scanner.nextInt();
                    System.out.println("Consulta em SQL:");
                    System.out.println("SELECT * FROM produtos WHERE codigo = " + codigo);
                    Produto produto = produtosDb.buscaProdutoPorCodigo(codigo);
                    if (produto != null) {
                        System.out.println("Produto encontrado: ");
                        System.out.println(produto);
                    } else {
                        System.out.println("Produto não encontrado.");
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } while (opcao != 0);
    }
}