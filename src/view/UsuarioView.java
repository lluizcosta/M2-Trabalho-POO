package view;

import controller.UsuarioController;
import model.Usuario;

import java.util.List;
import java.util.Scanner;

public class UsuarioView {

    private final UsuarioController controller;
    private final Scanner scanner;

    public UsuarioView() {
        this.controller = new UsuarioController();
        this.scanner = new Scanner(System.in);
    }

    public void exibirMenu() {
        int opcao;

        do {
            System.out.println("\n========== WHATSAPP - GERENCIAMENTO DE USUÁRIOS ==========");
            System.out.println("1. Cadastrar usuário");
            System.out.println("2. Buscar usuário por ID");
            System.out.println("3. Listar todos os usuários");
            System.out.println("4. Atualizar usuário");
            System.out.println("5. Excluir usuário");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> buscar();
                case 3 -> listar();
                case 4 -> atualizar();
                case 5 -> excluir();
                case 0 -> System.out.println("Encerrando o sistema...");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 0);
    }

    private void cadastrar() {
        System.out.println("\n--- CADASTRO DE USUÁRIO ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Biografia: ");
        String bio = scanner.nextLine();

        System.out.print("Telefone: ");
        String tel = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        controller.cadastrarUsuario(nome, bio, tel, senha);
    }

    private void buscar() {
        System.out.println("\n--- BUSCAR USUÁRIO ---");
        System.out.print("Informe o ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        Usuario u = controller.buscarUsuario(id);
        if (u != null) {
            System.out.println("\nID:        " + u.getId());
            System.out.println("Nome:      " + u.getNome());
            System.out.println("Biografia: " + u.getBiografia());
            System.out.println("Telefone:  " + u.getTelefone());
        }
    }

    private void listar() {
        System.out.println("\n--- LISTA DE USUÁRIOS ---");
        List<Usuario> lista = controller.listarUsuarios();

        if (lista == null || lista.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        System.out.printf("%-5s %-20s %-25s %-15s%n", "ID", "Nome", "Biografia", "Telefone");
        System.out.println("-".repeat(70));
        for (Usuario u : lista) {
            System.out.printf("%-5d %-20s %-25s %-15s%n",
                u.getId(), u.getNome(), u.getBiografia(), u.getTelefone());
        }
    }

    private void atualizar() {
        System.out.println("\n--- ATUALIZAR USUÁRIO ---");
        System.out.print("Informe o ID do usuário a atualizar: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Novo nome: ");
        String nome = scanner.nextLine();

        System.out.print("Nova biografia: ");
        String bio = scanner.nextLine();

        System.out.print("Novo telefone: ");
        String tel = scanner.nextLine();

        System.out.print("Nova senha: ");
        String senha = scanner.nextLine();

        controller.atualizarUsuario(id, nome, bio, tel, senha);
    }

    private void excluir() {
        System.out.println("\n--- EXCLUIR USUÁRIO ---");
        System.out.print("Informe o ID do usuário a excluir: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Tem certeza? (s/n): ");
        String conf = scanner.nextLine();
        if (conf.equalsIgnoreCase("s")) {
            controller.deletarUsuario(id);
        } else {
            System.out.println("Operação cancelada.");
        }
    }
}
