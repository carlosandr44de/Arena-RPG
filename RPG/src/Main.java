import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

    // Atributos
    Scanner entrada = new Scanner(System.in);
    Arena arena = new Arena();
    int opcao;

    // Switch case menu
    do {
        System.out.println("\n===== ARENA RPG =====");
        System.out.println("1 - Cadastrar personagem");
        System.out.println("2 - Listar personagens na arena");
        System.out.println("3 - Buscar personagem pelo nome");
        System.out.println("4 - Atacar");
        System.out.println("5 - Relatório da batalha");
        System.out.println("0 - Sair");
        System.out.println("Opção: ");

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
                System.out.println("5 - Xamã");
                System.out.println("Classe: ");

                int classe = entrada.nextInt();
                entrada.nextLine();

                if (classe < 1 || classe > 5) {
                    System.out.println("Opção inválida.");
                    break;
                }
                System.out.println("Digite o nome do recruta: ");
                String nome = entrada.nextLine();

                if (arena.buscar(nome) != -1) {
                    System.out.println("Já temos esse, jogue-o na fornalha!");
                    break;
                }

                System.out.println("Digite o nível (1 a 10):");
                int nivel = entrada.nextInt();
                entrada.nextLine();

                if (nivel < 1 || nivel > 10) {
                    System.out.println("Impossível um ser com esse nível! Coloque um nível de 1 a 10.");
                    return;
                }

                Personagem novo = null;

                // Opções de classes
                switch (classe) {
                    // 1. Guerreiro
                    case 1:
                        System.out.print("Força (1 a 10): ");
                        int forca = entrada.nextInt();
                        entrada.nextLine();
                        if (forca < 1 || forca > 10) {
                            System.out.println("Essa força... é mais de 8.000! Coloque uma força de 1 a 10.");
                            break;
                        }
                        novo = new Guerreiro(nome, nivel, forca);
                        break;

                    // 2. Mago
                    case 2:
                        System.out.print("Poder mágico (1 a 10): ");
                        int arcano = entrada.nextInt();
                        entrada.nextLine();
                        if (arcano < 1 || arcano > 10) {
                            System.out.println("Esse é o poder de um mago mestre! Coloque um arcano de 1 a 10.");
                            break;
                        }
                        novo = new Mago(nome, nivel, arcano);
                        break;

                    // 3. Arqueiro
                    case 3:
                        System.out.print("Precisão (1 a 10): ");
                        int precisao = entrada.nextInt();
                        entrada.nextLine();
                        if (precisao < 1 || precisao > 10) {
                            System.out.println("Esta precisão é estranha... Coloque uma precisão de 1 a 10.");
                            break;
                        }
                        novo = new Arqueiro(nome, nivel, precisao);
                        break;

                    // 4. Bárbaro
                    case 4:

                        System.out.print("Fúria (1 a 10): ");
                        int furia = entrada.nextInt();
                        entrada.nextLine();
                        if (furia < 1 || furia > 10) {
                            System.out.println("Fúria incontrolável... Coloque uma fúria de 1 a 10.");
                            break;
                        }
                        novo = new Barbaro(nome, nivel, furia);
                        break;

                    // 5. Xama 
                    case 5: 
                        System.out.print("Espírito (1 a 10): ");
                        int espirito = entrada.nextInt();
                        entrada.nextLine();
                        if (espirito < 1 || espirito > 10) {
                            System.out.println("Espírito não reconhecido... Selecione um espírito de 1 a 10.");
                            break;
                        }
                        novo = new Xama(nome, nivel, espirito);
                        break;

                    default:
                        System.out.println("Classe inválida.");
                        return;
                }

                if (novo != null) {
                    arena.cadastrar(novo);
                }
                break;

            // 2. Listagem da arena
            case 2:
                arena.listar();
                break;
            
            // 3. Verificação de personagem 
            case 3:
                System.out.print("Digite o nome: ");
                String busca = entrada.nextLine();
                int posicao = arena.buscar(busca);

                if (posicao != -1) {
                    System.out.println("Lugar " + (posicao + 1) + " | " + arena.getPersonagem(posicao));
                } else {
                    System.out.println("Personagem não encontrado.");
                }
                break;

            // Seleção de personagens do turno
            case 4:
                System.out.print("Nome do atacante: ");
                String atacante = entrada.nextLine();

                System.out.print("Nome do alvo: ");
                String alvo = entrada.nextLine();

                arena.atacar(atacante, alvo);
                break;

            // Relatório de batalha
            case 5:
                arena.relatorio();
                break;
            
            // Saír do programa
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