public class Personagem {

    // Atributos (privados)
    private String nome;
    private int nivel, vida, vidaInicial, defesa;
    private boolean congelado;

    // Construtor
    public Personagem(String nome, int nivel, int vidaInicial, int defesa) {
        this.nome = nome;
        this.nivel = nivel;
        this.vida = vidaInicial;
        this.vidaInicial = vidaInicial;
        this.defesa = defesa;
        this.congelado = false;
    }

    // Getters: permitem ler atributos privados de fora da classe
    public String getNome() {
        return nome;
    }

    public int getNivel() {
        return nivel;
    }

    public int getVida() {
        return vida;
    }

    public int getVidaInicial() {
        return vidaInicial;
    }

    public int getDefesa() {
        return defesa;
    }
    public boolean isCongelado() {
        return congelado;
    }
    public void congelar() {
        congelado = true;
    }
    public void descongelar() {
        congelado = false;
    }

    public int calcularDano() {
      return 0; 
    }

    // Métodos
    // Aplica o dano descontando a defesa
    public void receberDano(int dano) {
        
    int danoReal = dano - defesa;

        // Impede o valor do dano ser negativo
        if (danoReal < 0) {
        danoReal = 0;
        }
        vida -= danoReal;

        // Impede o valor da vida ser negativa
        if (vida < 0) { 
            vida = 0;
        }
    }

    @Override
    public String toString() {
         return "Nome: " + nome +
               " | Nível: " + nivel +
               " | Vida: " + vida + "/" + vidaInicial +
               " | Defesa: " + defesa +
               (congelado ? " | [CONGELADO]" : "");
    }
}