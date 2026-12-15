
import java.util.Scanner;

public class Menu {

    public Menu() {

        Scanner entrada = new Scanner(System.in);
        Arena arena = new Arena();

        int opcao;

        System.out.println("Como posso lhe servir hoje, combatente?");

        do {

            System.out.println("\n===== ARENA RPG =====");
            System.out.println("1 - Cadastrar personagem");
            System.out.println("2 - Listar personagens na arena");
            System.out.println("3 - Buscar personagem pelo nome");
            System.out.println("4 - Atacar");
            System.out.println("5 - Relatório da batalha");
            System.out.println("0 - Sair");

            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {

                case 1:

                    System.out.println("====== CADASTRO DE PERSONAGEM ======");
                    System.out.println("Escolha uma classe:");
                    System.out.println("1 - Guerreiro");
                    System.out.println("2 - Mago");
                    System.out.println("3 - Arqueiro");
                    System.out.println("4 - Bárbaro");

                    int classe = entrada.nextInt();
                    entrada.nextLine();

                    System.out.println("Digite o nome do recruta:");
                    String nome = entrada.nextLine();

                    if (arena.buscar(nome) != -1) {
                        System.out.println("Já temos esse!");
                        break;
                    }

                    Personagem novo = null;

                    System.out.println("Digite o nível (1 a 10):");
                    int nivel = entrada.nextInt();

                    if (nivel < 1 || nivel > 10) {
                        System.out.println("Impossível um ser com esse nível!");
                        break;
                    }

                    // Opções de classes
                    switch (classe) {

                        // Guerreiro
                        case 1:

                            System.out.print("Força (1 a 10): ");
                            int forca = entrada.nextInt();

                            if (forca < 1 || forca > 10) {
                                System.out.println("Atributo inválido.");
                                break;
                            }

                            novo = new Guerreiro(nome, nivel, forca);
                            break;

                        // Mago
                        case 2:

                            System.out.print("Poder mágico (1 a 10): ");
                            int poderMagico = entrada.nextInt();

                            if (poderMagico < 1 || poderMagico > 10) {
                                System.out.println("Atributo inválido.");
                                break;
                            }

                            novo = new Mago(nome, nivel, poderMagico);
                            break;

                        // Arqueiro
                        case 3:

                            System.out.print("Precisão (1 a 10): ");
                            int precisao = entrada.nextInt();

                            if (precisao < 1 || precisao > 10) {
                                System.out.println("Atributo inválido.");
                                break;
                            }

                            novo = new Arqueiro(nome, nivel, precisao);
                            break;

                        // Bárbaro
                        case 4:

                            System.out.print("Fúria (1 a 10): ");
                            int furia = entrada.nextInt();

                            if (furia < 1 || furia > 10) {
                                System.out.println("Atributo inválido.");
                                break;
                            }

                            novo = new Barbaro(nome, nivel, furia);
                            break;

                        default:

                            System.out.println("Classe inválida.");
                            break;
                    }

                    if (novo != null) {
                        arena.cadastrar(novo);
                    }

                    break;

                case 2:

                    arena.listar();
                    break;

                case 3:

                    System.out.print("Digite o nome: ");
                    String busca = entrada.nextLine();

                    int posicao = arena.buscar(busca);

                    if (posicao != -1) {
                        System.out.println("Personagem encontrado!");

                        arena.buscar(nome);
                    } else {
                        System.out.println("Personagem não encontrado!");
                    }

                    break;

                case 4:

                    System.out.print("Nome do atacante: ");
                    String atacante = entrada.nextLine();

                    System.out.print("Nome do alvo: ");
                    String alvo = entrada.nextLine();

                    arena.atacar(atacante, alvo);
                    break;

                case 5:

                    arena.relatorio();
                    break;

                case 0:

                    System.out.println("Covarde!");
                    break;

                default:

                    System.out.println("Opção inválida!");
                    break;
            }

        } while (opcao != 0);

        entrada.close();
    }
}
