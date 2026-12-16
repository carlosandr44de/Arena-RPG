public class Personagem {

    // Atributos private: dados comuns a todos os personagens
    private String nome;
    private int nivel, vida, vidaInicial, defesa;
    private boolean congelado;

    // Métodos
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
    
    public void receberDano(int danoFinal) {
        receberDano(danoFinal, 0);
    }
    // Aplica o dano descontando a defesa ou a penetrando
    // Recebe o dano final já calculado 
    public void receberDano(int danoBruto, int penetracaoDefesa) {
        int defesaEfetiva = Math.max(0, this.defesa - penetracaoDefesa);
        int danoFinal = danoBruto - defesaEfetiva;
        // Impede o valor do dano ser negativo
        if (danoFinal < 1) {
        danoFinal = 1;
        }
        this.vida -= danoFinal;
        // Impede o valor da vida ser negativa
        if (this.vida < 0) { 
            this.vida = 0;
        }
    }

    @Override
    public String toString() {
         return "Nome: " + nome +
               " | Nível " + nivel +
               " | Vida: " + vida + "/" + vidaInicial +
               " | Defesa: " + defesa +
               (congelado ? " | [CONGELADO]" : "");
    }
}