import java.util.Scanner;

public class Programa {

    private SistemaLogistica sistema = new SistemaLogistica();
    private Scanner scanner = new Scanner(System.in);

    public void ExecutarPrograma() {

        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE LOGÍSTICA ===");
            System.out.println("1 - Cadastrar Rota");
            System.out.println("2 - Cadastrar Endereço");
            System.out.println("3 - Buscar Rota de um Endereço");
            System.out.println("4 - Listar Todas as Rotas");
            System.out.println("5 - Listar Todos os Endereços");
            System.out.println("6 - Exibir Rota Mais Rápida");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    cadastrarRota();
                    break;

                case 2:
                    cadastrarEndereco();
                    break;

                case 3:
                    buscarRotaDeEndereco();
                    break;

                case 4:
                    sistema.listarRotas();
                    break;

                case 5:
                    sistema.listarEnderecos();
                    break;

                case 6:
                    mostrarRotaMaisRapida();
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // ------------------- Métodos auxiliares do menu -------------------

    private void cadastrarRota() {
        System.out.print("Nome da rota: ");
        String nome = scanner.nextLine();

        System.out.print("Tempo estimado (minutos): ");
        int tempo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Condições da via: ");
        String condicoes = scanner.nextLine();

        System.out.print("Histórico de atrasos (minutos): ");
        int atrasos = scanner.nextInt();
        scanner.nextLine();

        sistema.cadastrarRota(nome, tempo, condicoes, atrasos);
    }

    private void cadastrarEndereco() {
        System.out.print("Endereço completo: ");
        String endereco = scanner.nextLine();

        System.out.print("Nome da rota vinculada: ");
        String rota = scanner.nextLine();

        sistema.cadastrarEndereco(endereco, rota);
    }

    private void buscarRotaDeEndereco() {
        System.out.print("Digite o endereço: ");
        String endereco = scanner.nextLine();

        Rota r = sistema.rotaDoEndereco(endereco);

        if (r == null) {
            System.out.println("Esse endereço não existe ou não tem rota associada.");
        } else {
            System.out.println("Rota encontrada:");
            System.out.println(r);
        }
    }

    private void mostrarRotaMaisRapida() {
        Rota r = sistema.rotaMaisRapida();

        if (r == null) {
            System.out.println("Nenhuma rota cadastrada.");
        } else {
            System.out.println("Rota mais rápida:");
            System.out.println(r);
        }
    }
}
