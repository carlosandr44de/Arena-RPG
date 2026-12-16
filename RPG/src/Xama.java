public class Xama extends Personagem {

    // Atributo próprio do xamã
    private int espirito;

    public Xama(String nome, int nivel, int espirito) {
        super(nome, nivel, 70 + nivel * 10, 6);
        this.espirito = espirito;
    }

    public int getEspirito() {
        return espirito;
    }

    @Override
    public int calcularDano() {
        System.out.println(getNome() + " invoca um espírito ancestral!");
        return getNivel() * 2 + espirito * 3;
    }

    public void congelarInimigo(Personagem alvo) {
        if (alvo == null || alvo == this) {
            System.out.println("Alvo inválido!");
            return;
        }

        alvo.congelar();
        System.out.println(alvo.getNome() + " fica frio aí!");
    }

    @Override
    public String toString() {
        return "Xamã | " + super.toString() + " | Espírito: " + espirito;
    }
} 