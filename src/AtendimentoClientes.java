import java.util.Scanner;

public class AtendimentoClientes {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] fila = new String[5]; // tamanho fixo
        int quantidade = 0;

        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE ATENDIMENTO ===");
            System.out.println("1 - Adicionar cliente");
            System.out.println("2 - Atender próximo cliente");
            System.out.println("3 - Listar clientes");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {

                case 1:
                    if (quantidade == fila.length) {
                        System.out.println("Fila cheia! Não é possível adicionar mais clientes.");
                    } else {
                        System.out.print("Nome do cliente: ");
                        String nome = sc.nextLine();

                        fila[quantidade] = nome;
                        quantidade++;

                        System.out.println("Cliente adicionado com sucesso!");
                    }
                    break;

                case 2:
                    if (quantidade == 0) {
                        System.out.println("Não há clientes para atender.");
                    } else {
                        System.out.println("Atendendo: " + fila[0]);

                        // Reorganiza os elementos
                        for (int i = 0; i < quantidade - 1; i++) {
                            fila[i] = fila[i + 1];
                        }

                        fila[quantidade - 1] = null;
                        quantidade--;
                    }
                    break;

                case 3:
                    if (quantidade == 0) {
                        System.out.println("Não há clientes aguardando.");
                    } else {
                        System.out.println("\nClientes na fila:");
                        for (int i = 0; i < quantidade; i++) {
                            System.out.println((i + 1) + " - " + fila[i]);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}1