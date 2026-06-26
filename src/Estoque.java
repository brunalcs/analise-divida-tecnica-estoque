// Sistema de Controle de Estoque e Vendas
// versao 1.0 - feito rapido pra entregar antes do prazo
// autor: equipe antiga

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Date;   // (nao usado)

public class Estoque {

    private static final double DESCONTO = 0.1;
    private static final double MIN_PARA_RECEBER_DESCONTO = 100;

    static String SENHA_ADMIN = "1234";  // senha do admin

    static ArrayList<Produto> produtos = new ArrayList<>();
    static ArrayList<String> hist = new ArrayList<>();  // historico

    static class Produto {
        String nome;
        double preco;
        int qtd;
    }

    // funcao que adiciona produto
    static void add(String n, double p, int q) {
        Produto prod = new Produto();
        prod.nome = n;
        prod.preco = p;
        prod.qtd = q;
        produtos.add(prod);
        hist.add(n);
        System.out.println("Produto adicionado!");
    }

    static double vender(String nome, int quantidade) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).nome.equals(nome)) {
                if (produtos.get(i).qtd >= quantidade) {
                    produtos.get(i).qtd = produtos.get(i).qtd - quantidade;
                    double total = calcular_total(produtos.get(i).preco, quantidade);
                    System.out.println("Venda realizada. Total: " + total);
                    return total;
                } else {
                    System.out.println("Estoque insuficiente");
                    return 0;
                }
            }
        }
        System.out.println("Produto nao encontrado");
        return 0;
    }

    // calcula o total de uma compra (usado no relatorio)
    static double calcular_total(double preco, int quantidade) {
        double total = preco * quantidade;

        if (total > MIN_PARA_RECEBER_DESCONTO) {             
            total = total * (1.0 - DESCONTO);
        }

        return total;
    }

    static void listar() {
        System.out.println("=== PRODUTOS ===");
        for (int i = 0; i < produtos.size(); i++) {
            System.out.println(produtos.get(i).nome + " - R$" + produtos.get(i).preco
                    + " - qtd: " + produtos.get(i).qtd);
        }
    }

    static void relatorio_estoque_baixo() {
        System.out.println("=== ESTOQUE BAIXO ===");
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).qtd < 5) {   // estoque baixo
                System.out.println(produtos.get(i).nome + " esta com estoque baixo ("
                        + produtos.get(i).qtd + ")");
            }
        }
    }

    // funcao antiga, nao usamos mais
    // static void exportar() {
    //     try {
    //         FileWriter f = new FileWriter("dados.txt");
    //         for (int i = 0; i < produtos.size(); i++) {
    //             f.write(produtos.get(i).nome + "\n");
    //         }
    //         f.close();
    //     } catch (Exception e) {}
    // }

    static void relatorio_vendas() {
        // TODO: implementar de verdade
    }

    private static String readTextField(Scanner sc, String field)  {
        System.out.printf("%s: ", field);
        return sc.next();
    }

     private static double readDoubleField(Scanner sc, String field)  {
        String value = readTextField(sc, field);
        double FALLBACK_VALUE = 0;

        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException ex) {
            System.out.printf("%s deve ser um valor numerico.\n", field);
            return FALLBACK_VALUE;
        }
    }

    private static int readIntField(Scanner sc, String field)  {
        String value = readTextField(sc, field);
        int FALLBACK_VALUE = 0;

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            System.out.printf("%s deve ser um valor numerico.\n", field);
            return FALLBACK_VALUE;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1-Cadastrar  2-Vender  3-Listar  4-Estoque baixo  5-Admin  0-Sair");
            String op = readTextField(sc, "Opção");

            if (op.equals("1")) {
                String nome = readTextField(sc, "Nome");

                double preco = readDoubleField(sc, "Preco");
                if (preco == 0) continue;

                int quantidade = readIntField(sc, "Qtd");
                if (quantidade == 0) continue;

                add(nome, preco, quantidade);
            } else if (op.equals("2")) {
                String nome = readTextField(sc, "Nome do produto");

                int quantidade = readIntField(sc, "Quantidade");
                if (quantidade == 0) continue;

                vender(nome, quantidade);
            } else if (op.equals("3")) {
                listar();
            } else if (op.equals("4")) {
                relatorio_estoque_baixo();
            } else if (op.equals("5")) {
                String senha = readTextField(sc, "Senha");

                if (senha.equals(SENHA_ADMIN)) {
                    System.out.println("Acesso liberado");
                } else {
                    System.out.println("Senha errada");
                }
            } else if (op.equals("0")) {
                break;
            } else {
                System.out.println("Opcao invalida");
            }
        }
    }
}