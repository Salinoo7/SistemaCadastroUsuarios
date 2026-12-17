import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>();
        Scanner entrada = new Scanner(System.in);

        menu(entrada, nomes);

        entrada.close();


    }

    public static void menu(Scanner entrada, ArrayList<String> nomes) {
        int opcao;
        do {
            System.out.println("=====SISTEMA DE CADASTRO=====\n");
            System.out.println("MENU\n");
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Buscar usuários");
            System.out.println("4 - Remover usuários");
            System.out.println("5 - Sair\n");
            System.out.println("==========================================\n");
            System.out.println("Escolha uma opção:");
            System.out.println("Aguardando entrada do usuário...\n");

            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Qual o nome do usuário?\n");
                    String nomeUsuario = entrada.nextLine();
                    if (nomeUsuario.trim().isEmpty()) {
                        System.out.println("Nome invalido");
                    } else {
                        nomes.add(nomeUsuario.trim());
                        System.out.println("Nome cadastrado com sucesso!\n");
                    }
                    break;
                case 2:
                    System.out.println("Listagem de usuário\n");
                    if (nomes.isEmpty()) {
                        System.out.println("Não existem usuários cadastrados!\n");
                    } else {
                        System.out.println("Usuários Cadastrados: \n");
                        for (int i = 0; i < nomes.size(); i++) {
                            System.out.println((i + 1) + "-" + nomes.get(i));
                            System.out.println("  ");
                        }
                    }
                    break;
                case 3:
                    System.out.println("Digite o nome do usuário que dejesa buscar: \n");
                    String nome = entrada.nextLine();
                    boolean encontrado = false;
                    for (int i = 0; i < nomes.size(); i++) {
                        if (nome.equalsIgnoreCase(nomes.get(i))) {
                            encontrado = true;
                            break;
                        }
                    }
                    if (encontrado) {
                        System.out.println("Usuário encontrado!");
                    } else {
                        System.out.println("Usuário não encontrado! ");
                    }
                    break;

                case 4:
                    System.out.println("Digite o nome do usuário que deseja remover: ");
                    String nomeRemove = entrada.nextLine();
                    boolean localizado = false;
                    for (int i = 0; i < nomes.size(); i++) {
                        if (nomeRemove.equalsIgnoreCase(nomes.get(i))) {
                            nomes.remove(i);
                            localizado = true;
                            break;
                        }
                    }
                    if (localizado) {
                        System.out.println("Usuário removido");
                    } else {
                        System.out.println("Usuário não localizado!");
                    }
                    break;
                case 5:
                    System.out.println("Programa encerrado!\n");
                    break;
                default:
                    System.out.println("Opção inválida\n");
                    break;
            }
        } while (opcao != 5);
    }
}
