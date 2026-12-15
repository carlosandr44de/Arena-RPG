import java.util.ArrayList;

public class RelatorioBatalha {

    public static void gerar(Arena arena) {

        ArrayList<Personagem> personagens =
            arena.getPersonagens();

        int danoTotal = 0;

        int guerreirosDerrotados = 0;
        int magosDerrotados = 0;
        int arqueirosDerrotados = 0;
	    int xamasDerrotados = 0;

        System.out.println("===== RELATORIO DA BATALHA =====");

        // Percorre todos os personagens
        for (int i = 0; i < personagens.size(); i++) {

            Personagem p = personagens.get(i);

            danoTotal += p.getDanoCausado();

            if (p.estaDerrotado()) {

                if (p instanceof Guerreiro) {
                    guerreirosDerrotados++;

                } else if (p instanceof Mago) {
                    magosDerrotados++;

                } else if (p instanceof Arqueiro) {
                    arqueirosDerrotados++;
                
		} else if (p instaceof Xama){
		    xamasDerrotados++;  
		
		} else {
                System.out.println("Na arena: " + p.getNome()
                    + " - Vida: " + p.getVida());
            }
        }

        System.out.println("\n===== RESULTADO =====");

        System.out.println("Dano total causado: " + danoTotal);
	
        System.out.println("Guerreiros derrotados: "
            + guerreirosDerrotados);

        System.out.println("Magos derrotados: "
            + magosDerrotados);

        System.out.println("Arqueiros derrotados: "
            + arqueirosDerrotados);

	System.out.println("Xamas derrotas:"
		+ xamasDerrotados);

        System.out.println("\nLugares livres: "
            + arena.getLugaresLivres());

        System.out.println("Capacidade da arena: "
            + arena.getCapacidade());
    }
}