package sistemaeventos;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SistemaEventos sistema = new SistemaEventos();

        sistema.carregarEventos(); 

        System.out.println("=== Sistema de Eventos ===");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Cidade: ");
        String cidade = sc.nextLine();

        Usuario usuario = sistema.cadastrarUsuario(nome, email, cidade);

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar Evento");
            System.out.println("2 - Listar Eventos");
            System.out.println("3 - Confirmar Presença");
            System.out.println("4 - Cancelar Presença");
            System.out.println("5 - Meus Eventos");
            System.out.println("0 - Sair");

            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Digite um número válido!");
                continue;
            }

            switch (opcao) {
                case 1:
                    sistema.cadastrarEvento(sc);
                    break;

                case 2:
                    sistema.listarEventos();
                    break;

                case 3:
                    sistema.confirmarPresenca(usuario, sc);
                    break;

                case 4:
                    sistema.cancelarPresenca(usuario, sc);
                    break;

                case 5:
                    sistema.listarEventosUsuario(usuario);
                    break;

                case 0:
                    System.out.println("Saindo do sistema...");
                    sistema.salvarEventos();
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}