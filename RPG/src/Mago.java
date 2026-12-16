public class Mago extends Personagem {

    // Atributo próprio do mago
    private int arcano;

    // Vida inicial (40 + nivel * 10) e defesa (4) são fixas da classe Mago
    public Mago(String nome, int nivel, int arcano) {
        super(nome, nivel, 40 + nivel * 10, 3);
        this.arcano = arcano;
    }

    public int getArcano() {
        return arcano;
    }

    // Dano do ataque comum específico da classe
    @Override
    public int calcularDano() {
        System.out.println(getNome() + " lança um projétil mágico!");
        return getNivel() * 2 + arcano * 2;
    }

    @Override
    public String toString() {
        return "Mago | " + super.toString() + " | Poder mágico: " + arcano;
    }
}