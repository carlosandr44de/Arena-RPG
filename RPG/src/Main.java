public class Main {
    public static void main(String[] args) {

        Arena arena = new Arena();

        // Cadastro
        Personagem g1 = new Guerreiro("Ale, O grande", 1, 1);
        Personagem a1 = new Arqueiro("Arch", 1, 1);
        Personagem b1 = new Barbaro("Valéria", 1, 1);
        Personagem j1 = new Xama("Frost", 1, 1);

        arena.cadastrar(g1);
        arena.cadastrar(a1);
        arena.cadastrar(b1);
        arena.cadastrar(j1);

        System.out.println("\n--- PERSONAGENS CADASTRADOS ---");
        arena.listar();

        System.out.println("\n--- TURNOS ---");
        arena.atacar("Ale, O grande", "Arch");
        arena.congelar("Frost", "Ale, O grande");
        arena.atacar("Ale, O grande", "Arch"); // Deve perder o turno por estar congelado
        arena.atacar("Valéria", "Frost");

        arena.relatorio();
    }
}



