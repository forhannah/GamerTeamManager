import java.util.ArrayList;
import java.util.Scanner;

public class GamerTeamManager {

    
    static class Jogador{
        String nome;
        String funcao;
        int pontuacao;

        Jogador(String nome, String funcao, int pontuacao) {
            this.nome = nome;
            this.funcao = funcao;
            this.pontuacao = pontuacao;
        }
    }

    static ArrayList<Jogador> jogadores = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // 
        jogadores.add(new Jogador("Fallen", "AWPer", 2500));
        jogadores.add(new Jogador("Coldzera", "Rifler", 2300));

        int opcao;
        do {
            System.out.println("\n===== GAMERTEAM MANAGER =====");
            System.out.println("1 - Cadastrar jogador");
            System.out.println("2 - Listar jogadores");
            System.out.println("3 - Buscar jogador");
            System.out.println("4 - Sair");
            System.out.println("5 - Atualizar pontos");
            System.out.print("Escolha uma opção do menu: ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1:
                    cadastrarJogador();
                    break;
                case 2:
                    listarJogadores();
                    break;
                case 3:
                    buscarJogador();
                    break;
                case 4:
                    System.out.println("Encerrando o sistema...");
                    break;
                case 5:
                    atualizarPontuacao();
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 4);
    }

    static void cadastrarJogador() {
        System.out.println("\n--- CADASTRO DE JOGADOR ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Função: ");
        String funcao = scanner.nextLine();
        System.out.print("Pontuação inicial: ");
        int pontuacao = Integer.parseInt(scanner.nextLine());

        jogadores.add(new Jogador(nome, funcao, pontuacao));
        System.out.println("Jogador cadastrado com sucesso!");
    }

    static void listarJogadores() {
        System.out.println("\n--- LISTA DE JOGADORES ---");
        if (jogadores.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }
        for (Jogador j : jogadores) {
            System.out.println(j.nome + " | " + j.funcao + " | " + j.pontuacao + " pontos");
        }
    }

    static void buscarJogador() {
        System.out.println("\n--- BUSCA DE JOGADOR ---");
        System.out.print("Nome do jogador: ");
        String nomeBusca = scanner.nextLine();

        for (Jogador j : jogadores) {
            if (j.nome.equalsIgnoreCase(nomeBusca)) {
                System.out.println("Encontrado: " + j.nome + " | " + j.funcao + " | " + j.pontuacao + " pontos");
                return;
            }
        }
        System.out.println("Jogador não encontrado.");
    }
    static void atualizarPontuacao() {
        System.out.println("\n--- ATUALIZAÇÃO DE RANKING ---");
        System.out.print("Qual jogador deseja atualizar? ");
        String nomeBusca = scanner.nextLine();

        for (Jogador jogadorAtual : jogadores) {
            if (jogadorAtual.nome.equalsIgnoreCase(nomeBusca)) {
                System.out.print("Quantos pontos ele ganhou hoje? ");
                int pontosNovos = Integer.parseInt(scanner.nextLine());

                jogadorAtual.pontuacao += pontosNovos;

                System.out.println("SUCESSO! A pontuação de " + jogadorAtual.nome
                        + " subiu para " + jogadorAtual.pontuacao + " pontos!");
           return; // 
            }
        }


        System.out.println("ERRO: Jogador \"" + nomeBusca + "\" não encontrado.");
    }
}