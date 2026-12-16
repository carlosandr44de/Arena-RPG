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
            System.out.print("Opção: ");

            opcao = entrada.nextInt();
            entrada.nextLine();

            // Escolha de classe
            switch (opcao) {
                case 1:
                    // Avisa logo de cara se já não há vagas disponíveis na arena
                    if (!arena.temLugarLivre()) {
                        System.out.println("Arena lotada.");
                        break;
                    }

                    System.out.println("====== CADASTRO DE PERSONAGEM ======");
                    System.out.println("Escolha uma classe:");
                    System.out.println("1 - Guerreiro");
                    System.out.println("2 - Mago");
                    System.out.println("3 - Arqueiro");
                    System.out.println("4 - Bárbaro");
                    System.out.println("5 - Xamã");

                    // Repete apenas a escolha da classe até digitar um valor válido de 1 a 5
                    int classe;
                    do {
                        System.out.print("Classe: ");
                        classe = entrada.nextInt();
                        entrada.nextLine();

                        if (classe < 1 || classe > 5) {
                            System.out.println("Classe inválida.");
                        }
                    } while (classe < 1 || classe > 5);

                    System.out.print("Digite o nome do recruta: ");
                    String nome = entrada.nextLine();

                    if (arena.buscar(nome) != -1) {
                        System.out.println("Já temos esse, jogue-o na fornalha!");
                        break;
                    }

                    // Repete apenas a leitura do nível até ficar entre 1 e 10, sem voltar ao menu
                    int nivel;
                    do {
                        System.out.print("Digite o nível (1 a 10): ");
                        nivel = entrada.nextInt();
                        entrada.nextLine();

                        if (nivel < 1 || nivel > 10) {
                            System.out.println("Impossível um ser com esse nível! Coloque um nível de 1 a 10.");
                        }
                    } while (nivel < 1 || nivel > 10);

                    Personagem novo = null;

                    // Opções de classes
                    switch (classe) {
                        // 1. Guerreiro
                        case 1:
                            // Repete apenas a força até ficar entre 1 e 10
                            int forca;
                            do {
                                System.out.print("Força (1 a 10): ");
                                forca = entrada.nextInt();
                                entrada.nextLine();

                                if (forca < 1 || forca > 10) {
                                    System.out.println("Essa força... é mais de 8.000! Coloque uma força de 1 a 10.");
                                }
                            } while (forca < 1 || forca > 10);
                            novo = new Guerreiro(nome, nivel, forca);
                            break;

                        // 2. Mago
                        case 2:
                            // Repete apenas o poder mágico até ficar entre 1 e 10
                            int arcano;
                            do {
                                System.out.print("Poder mágico (1 a 10): ");
                                arcano = entrada.nextInt();
                                entrada.nextLine();

                                if (arcano < 1 || arcano > 10) {
                                    System.out.println("Esse é o poder de um mago mestre! Coloque um arcano de 1 a 10.");
                                }
                            } while (arcano < 1 || arcano > 10);
                            novo = new Mago(nome, nivel, arcano);
                            break;

                        // 3. Arqueiro
                        case 3:
                            // Repete apenas a precisão até ficar entre 1 e 10
                            int precisao;
                            do {
                                System.out.print("Precisão (1 a 10): ");
                                precisao = entrada.nextInt();
                                entrada.nextLine();

                                if (precisao < 1 || precisao > 10) {
                                    System.out.println("Esta precisão é estranha... Coloque uma precisão de 1 a 10.");
                                }
                            } while (precisao < 1 || precisao > 10);
                            novo = new Arqueiro(nome, nivel, precisao);
                            break;

                        // 4. Bárbaro
                        case 4:
                            // Repete apenas a fúria até ficar entre 1 e 10
                            int furia;
                            do {
                                System.out.print("Fúria (1 a 10): ");
                                furia = entrada.nextInt();
                                entrada.nextLine();

                                if (furia < 1 || furia > 10) {
                                    System.out.println("Fúria incontrolável... Coloque uma fúria de 1 a 10.");
                                }
                            } while (furia < 1 || furia > 10);
                            novo = new Barbaro(nome, nivel, furia);
                            break;

                        // 5. Xamã
                        case 5:
                            // Repete apenas o espírito até ficar entre 1 e 10
                            int espirito;
                            do {
                                System.out.print("Espírito (1 a 10): ");
                                espirito = entrada.nextInt();
                                entrada.nextLine();

                                if (espirito < 1 || espirito > 10) {
                                    System.out.println("Espírito não reconhecido... Selecione um espírito de 1 a 10.");
                                }
                            } while (espirito < 1 || espirito > 10);
                            novo = new Xama(nome, nivel, espirito);
                            break;

                        default:
                            System.out.println("Classe inválida.");
                            break;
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

                    int indiceAtacante = arena.buscar(atacante);
                    if (indiceAtacante != -1 && arena.getPersonagem(indiceAtacante) instanceof Mago) {
                        // Repete apenas a seleção da ação/poder do Mago até digitar entre 0 e 3
                        int habilidade;
                        do {
                            System.out.println("Escolha a ação do Mago:");
                            System.out.println("0 - Ataque Básico (Projétil Mágico)");
                            System.out.println("1 - Chama Arcana (penetra metade da defesa)");
                            System.out.println("2 - Égide Etérea (absorve o próximo golpe)");
                            System.out.println("3 - Pulso de Força");
                            System.out.print("Ação: ");

                            habilidade = entrada.nextInt();
                            entrada.nextLine();

                            if (habilidade < 0 || habilidade > 3) {
                                System.out.println("Poder inválido! Escolha entre 0 e 3.");
                            }
                        } while (habilidade < 0 || habilidade > 3);

                        // Só pede alvo depois que o poder escolhido for válido (exceto na Égide, que é auto-buff)
                        if (habilidade == 0) {
                            System.out.print("Nome do alvo: ");
                            String alvo = entrada.nextLine();
                            arena.atacar(atacante, alvo);
                        } else if (habilidade == 2) {
                            arena.usarHabilidade(atacante, null, habilidade);
                        } else {
                            System.out.print("Nome do alvo: ");
                            String alvo = entrada.nextLine();
                            arena.usarHabilidade(atacante, alvo, habilidade);
                        }
                    } else {
                        System.out.print("Nome do alvo: ");
                        String alvo = entrada.nextLine();
                        arena.atacar(atacante, alvo);
                    }
                    break;

                // Relatório de batalha
                case 5:
                    arena.relatorio();
                    break;

                // Sair do programa
                case 0:
                    System.out.println("Covarde!");
                    break;

                default:
                    System.out.println("Opção de menu inválida!");
                    break;
            }
        } while (opcao != 0);

        entrada.close();
    }
}