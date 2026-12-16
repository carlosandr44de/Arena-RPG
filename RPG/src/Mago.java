public class Mago extends Personagem {

    // Atributo próprio do mago
    private int arcano;
    private boolean egideAtiva;

    // Vida inicial (40 + nivel * 10) e defesa (3) são fixas da classe Mago
    public Mago(String nome, int nivel, int arcano) {
        super(nome, nivel, 40 + nivel * 10, 3);
        this.arcano = arcano;
        this.egideAtiva = false;
    }

    public int getArcano() {
        return arcano;
    }

    public boolean isEgideAtiva() {
        return egideAtiva;
    }

    // Dano do ataque comum específico da classe
    @Override
    public int calcularDano() {
        System.out.println(getNome() + " lança um projétil mágico!");
        return getNivel() * 2 + arcano * 4;
    }

    public int calcularDanoChama() {
        System.out.println(getNome() + " conjura Chama Arcana!");
        return getNivel() * 3 + arcano * 4;
    }

    public int calcularPenetracaoDefesa(int defesaAlvo) {
        return defesaAlvo / 2;
    }

    public void ativarEgide() {
        egideAtiva = true;
        System.out.println(getNome() + " invoca Égide Etérea para absorver o próximo golpe!");
    }

    public int calcularDanoPulso() {
        System.out.println(getNome() + " libera um Pulso de Força!");
        return getNivel() * 2 + arcano * 2;
    }

    // A Égide absorve um golpe completo e então se dissipa
    @Override
    public void receberDano(int dano) {
        receberDano(dano, 0);
    }

    @Override
    public void receberDano(int dano, int penetracaoDefesa) {
        if (egideAtiva) {
            egideAtiva = false;
            System.out.println("A Égide Etérea de " + getNome() + " absorveu o golpe!");
            return;
        }

        super.receberDano(dano, penetracaoDefesa);
    }

    @Override
    public String toString() {
        return "Mago | " + super.toString() +
               " | Poder mágico: " + arcano +
               (egideAtiva ? " | [ÉGIDE ATIVA]" : "");
    }
}