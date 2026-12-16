public class Arena {

    // Atributos
    // O vetor "lugares" guarda os personagens
    private Personagem[] lugares = new Personagem[10];
    private int totalDano = 0;

    // Variáveis de derrotados
    private int derrotadosGuerreiro = 0;
    private int derrotadosMago = 0;
    private int derrotadosArqueiro = 0;
    private int derrotadosBarbaro = 0;
    private int derrotadosXama = 0;

    // Métodos
    // Lê o nome dos personagens em cada índice
    public int buscar(String nome) {
        for (int i = 0; i < lugares.length; i++) {
            // Ignora letras maiúsculas/minúsculas no índice do personagem
            if (lugares[i] != null && lugares[i].getNome().equalsIgnoreCase(nome)) {
                return i;
            }
        }
        // Caso contrário, irá ser retornado um indice inexistente
        return -1;
    }

    public Personagem getPersonagem(int posicao) {
        if(posicao < 0 || posicao >= lugares.length) {
            return null;
        }
        return lugares[posicao];
    }

    // Cadastro de dados do personagem
    public void cadastrar(Personagem personagem) {
        if (buscar(personagem.getNome()) != -1) {
            System.out.println("Personagem já cadastrado na arena.");
            return;
        }

        for (int i = 0; i < lugares.length; i++) {
            if (lugares[i] == null) {
                lugares[i] = personagem;
                System.out.println("Personagem cadastrado no lugar " + (i + 1) + ".");
                return;
            }
        }
        System.out.println("Arena cheia!");
    }

    // Faz uma impressão do vetor "lugares[]"
    public void listar() {
        boolean vazio = true;
        for (int i = 0; i < lugares.length; i++) {
            if(lugares[i] != null) {
                vazio = false;
                Personagem p = lugares[i];
                System.out.println("Lugar " + (i + 1) + " | " + p);
            }
        }
        if (vazio) {
            System.out.println("Nenhum personagem na arena.");
        }
    }

    public void congelar(String nomeXama, String nomeAlvo) {
        int posXama = buscar(nomeXama);
        int posAlvo = buscar(nomeAlvo);

        if (posXama == -1 || posAlvo == -1) {
            System.out.println("Personagem não encontrado!");
            return;
        }

        Personagem atacante = lugares[posXama];
        Personagem alvo = lugares[posAlvo];

        if (!(atacante instanceof Xama)) {
            System.out.println("Somente o Xamã pode usar essa habilidade!");
            return;
        }
        ((Xama) atacante).congelarInimigo(alvo);
    }

    // Sistema de ataque
    public void atacar(String nomeAtacante, String nomeAlvo) {
        // Utiliza o método "buscar"
        int indiceAtacante = buscar(nomeAtacante);
        int indiceAlvo = buscar(nomeAlvo);

        if (indiceAlvo == -1 || indiceAtacante == -1) {
            System.out.println("Personagem não encontrado.");
            return;
        }

        if (indiceAtacante == indiceAlvo) {
            System.out.println("Não se mate e lute pela vitória!");
            return;
        }

        // Define quem ataca e quem apanha
        Personagem pAtacante = lugares[indiceAtacante];
        Personagem pAlvo = lugares[indiceAlvo];

        // Verifica se o atacante está congelado
        if(pAtacante.isCongelado()) {
            System.out.println(pAtacante.getNome() + " está congelado e perdeu seu turno.");
            pAtacante.descongelar();
            return;
        }

        // Sistema de dano
        int danoBruto = pAtacante.calcularDano();
        int danoFinal = danoBruto - pAlvo.getDefesa();
        if (danoFinal < 1) {
            danoFinal = 1;
        }

        // Sistema de vida
        int vidaAntes = pAlvo.getVida();
        pAlvo.receberDano(danoFinal);
        int vidaDepois = pAlvo.getVida();

        int danoReal = vidaAntes - vidaDepois;
        totalDano += danoReal;

        // Print das informações pós-turno
        System.out.println(
            pAtacante.getNome() + " causou " + danoBruto + " - " + pAlvo.getDefesa() + 
        " = " + danoFinal + " de dano em " + pAlvo.getNome() +
        ". Vida de " + pAlvo.getNome() + ": " + vidaDepois);
            
        // Contabilizador de derrotas de cada classe
        if (pAlvo.getVida() <= 0) {
            if (pAlvo instanceof Guerreiro) {
                derrotadosGuerreiro++;
            } else if (pAlvo instanceof Mago) {
                derrotadosMago++;
            } else if (pAlvo instanceof Arqueiro) {
                derrotadosArqueiro++;
            } else if (pAlvo instanceof Barbaro) {
                derrotadosBarbaro++;
            } else if (pAlvo instanceof Xama) {
                derrotadosXama++;
            }

            lugares[indiceAlvo] = null;
            System.out.println(pAlvo.getNome() + " foi derrotado(a) e saiu da arena.");
        }
    }

    // Relatório (parte dentro de Arena.java)
    public void relatorio() {
        int naArena = 0;
        int livres = 0;

        for(int i = 0; i < lugares.length; i++) {
            if (lugares[i] != null) {
                naArena++;
            } else {
                livres++;
            }
        }
        System.out.println("\n=== Relatório da batalha ===" +
        "\nTotal de dano causado: " + totalDano + 
        "\nnGuerreiros derrotados: " + derrotadosGuerreiro + 
        "\nMagos derrotados: " + derrotadosMago + 
        "\nArqueiros derrotados: " + derrotadosArqueiro +
        "\nBárbaros derrotados: " + derrotadosBarbaro +
        "\nXamãs derrotados: " + derrotadosXama +
        "\nPersonagens na arena: " + naArena +
        "\nLugares livres: " + livres);
    }
}