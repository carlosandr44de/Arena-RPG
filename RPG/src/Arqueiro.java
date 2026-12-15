public class Arqueiro extends Personagem {

    // Atributo específico do arqueiro
    private int precisao;

    // Vida inicial (50 + nivel * 10) e defesa (6) são fixas da classe Arqueiro 
    public Arqueiro(String nome, int nivel, int precisao) {
        super(nome, nivel, 50 + nivel * 10, 6);
        this.precisao = precisao;
    }

    public int getPrecisao() {
        return precisao;
    }

    // Dano do ataque específico da classe
    @Override
    public int calcularDano() {
        System.out.println(getNome() + " dispara uma flecha!");
        return getNivel() * 3 + precisao * 3;
    }

    @Override
    public String toString() {
        return "Arqueiro | " + super.toString() + " | Precisão: " + precisao;
    }   
}