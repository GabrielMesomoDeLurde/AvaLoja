package Fag;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<LojaProdutos> produtos = new ArrayList<>();

        int notas50 = 5;
        int notas20 = 5;
        int notas10 = 5;

        double saldoCaixa = (notas50 * 50) + (notas20 * 20) + (notas10 * 10);

        int opcao = 0;

        while (opcao != 5) {
            System.out.println("=== SISTEMA DE LOJA ===");
            System.out.println("1 - Cadastrar um produto");
            System.out.println("2 - Listar produtos disponíveis");
            System.out.println("3 - Realizar venda");
            System.out.println("4 - Mostrar o caixa");
            System.out.println("5 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do produto: ");
                    String nome = sc.nextLine();

                    boolean existe = false;
                    for (LojaProdutos p : produtos) {
                        if (p.getNome().equalsIgnoreCase(nome)) {
                            existe = true;
                            break;
                        }
                    }

                    if (existe) {
                        System.out.println("Produto já está cadastrado");
                        break;
                    }

                    System.out.print("Preço: ");
                    double preco = sc.nextDouble();
                    System.out.print("Estoque: ");
                    int estoque = sc.nextInt();

                    if (nome.isEmpty() || preco <= 0 || estoque < 0) {
                        System.out.println("Dados inválidos.");
                    } else {
                        produtos.add(new LojaProdutos(nome, preco, estoque));
                        System.out.println("Produto cadastrado com sucesso");
                    }
                    break;

                case 2:
                    if (produtos.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado");
                    } else {
                        System.out.println("--- Lista de Produtos ---");
                        for (LojaProdutos p : produtos) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 3:
                    if (produtos.isEmpty()) {
                        System.out.println("Não tem produtos para venda.");
                        break;
                    }

                    System.out.println("--- Escolha um produto ---");
                    for (int i = 0; i < produtos.size(); i++) {
                        System.out.println((i + 1) + " - " + produtos.get(i));
                    }

                    System.out.print("Número do produto: ");
                    int escolha = sc.nextInt() - 1;

                    if (escolha < 0 || escolha >= produtos.size()) {
                        System.out.println("Produto inválido.");
                        break;
                    }

                    LojaProdutos prod = produtos.get(escolha);

                    System.out.print("Quantidade: ");
                    int qtd = sc.nextInt();

                    if (qtd > prod.getEstoque()) {
                        System.out.println("Fora de estoque");
                        break;
                    }

                    double total = prod.getPreco() * qtd;
                    System.out.println("Total: R$ " + total);

                    System.out.print("Valor pago: ");
                    double pago = sc.nextDouble();

                    if (pago < total) {
                        System.out.println("Valor insuficiente.");
                        break;
                    }

                    double troco = pago - total;
                    double trocoRestante = troco;
                    int t50 = 0, t20 = 0, t10 = 0;

                    while (trocoRestante >= 50 && notas50 > 0) {
                        trocoRestante -= 50;
                        notas50--;
                        t50++;
                    }
                    while (trocoRestante >= 20 && notas20 > 0) {
                        trocoRestante -= 20;
                        notas20--;
                        t20++;
                    }
                    while (trocoRestante >= 10 && notas10 > 0) {
                        trocoRestante -= 10;
                        notas10--;
                        t10++;
                    }

                    if (trocoRestante > 0.009) {
                        System.out.println("Não há notas para o troco.");
                        notas50 += t50;
                        notas20 += t20;
                        notas10 += t10;
                        break;
                    }

                    System.out.println("Troco: R$ " + troco);
                    System.out.println("Notas usadas: " + t50 + "x50, " + t20 + "x20, " + t10 + "x10");

                    prod.setEstoque(prod.getEstoque() - qtd);
                    saldoCaixa += total;
                    saldoCaixa -= troco;

                    System.out.println("Venda concluída, Obrigado!");
                    break;

                case 4:
                    System.out.println("Saldo do caixa disponível: R$ " + saldoCaixa);
                    System.out.println("Notas de 50: " + notas50);
                    System.out.println("Notas de 20: " + notas20);
                    System.out.println("Notas de 10: " + notas10);
                    break;

                case 5:
                    System.out.println("Obrigado por utilizar nosso mercado 😊 volte sempre!");
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        }

        sc.close();
    }
}
