
package personagem;

public class RelatorioBatalha {

    public static void gerar(Arena arena) {

        int guerreirosDerrotados = 0;
        int barbarosDerrotados = 0;
        int arqueirosDerrotados = 0;
        int xamasDerrotados = 0;

        for (int i = 0; i < 10; i++) {

            Personagem p = arena.getPersonagem(i);
            if (p != null && p.getVida() <= 0) {

                if (p instanceof Guerreiro) {
                    guerreirosDerrotados++;

                } else if (p instanceof Barbaro) {
                    barbarosDerrotados++;

                } else if (p instanceof Arqueiro) {
                    arqueirosDerrotados++;

                } else if (p instanceof Xama) {
                    xamasDerrotados++;
                }
            }
        }

        int totalDerrotados = guerreirosDerrotados
                + barbarosDerrotados
                + arqueirosDerrotados
                + xamasDerrotados;

        System.out.println("\n================================");
        System.out.println("       HISTORICO DA ARENA");
        System.out.println("================================");

        System.out.println("\n===== GUERREIROS CAIDOS =====");

        System.out.println("Guerreiros: " + guerreirosDerrotados);
        System.out.println("Barbaros: " + barbarosDerrotados);
        System.out.println("Arqueiros: " + arqueirosDerrotados);
        System.out.println("Xamas: " + xamasDerrotados);

        System.out.println("--------------------------------");
        System.out.println("SACRIFICIOS DA ARENA: " + totalDerrotados);

        System.out.println("\n===== METAS E CONQUISTAS =====");

        if (totalDerrotados == 0) {

            System.out.println("Ainda nao houve sangue!");
            System.out.println("A arena aguarda seu primeiro SACRIFICIO.");

        } else if (totalDerrotados <= 2) {

            System.out.println("CONQUISTA: O PRIMEIRO SANGUE DERRAMADO!");
            System.out.println("Voce derrotou " + totalDerrotados
                    + " O começo perfeito para uma guerra perfeita!");

        } else if (totalDerrotados <= 5) {

            System.out.println("CONQUISTA: O DESCENDENTE DE CAIM!");
            System.out.println("Voce ja derrotou " + totalDerrotados
                    + " inimigos. Continue lutando!");

        } else if (totalDerrotados <= 10) {

            System.out.println("CONQUISTA: O HEROI DO OLIMPO!!");
            System.out.println(totalDerrotados
                    + " inimigos cairam diante de voce!");

        } else if (totalDerrotados <= 20) {

            System.out.println("CONQUISTA:  APÓSTOLO NEGRO DE KHORNE!");
            System.out.println("DIVINO ! " + totalDerrotados
                    + " inimigos foram derrotados!");

        } else {

            System.out.println("CONQUISTA: DOPAMINA SANGRENTA!");
            System.out.println("Mais de 20 inimigos derrotados!");
            System.out.println("O livro escrito no Olimpo conta a historia de seus feitos!");
        }

        System.out.println("\n===== SANGUE DERRAMADO =====");
        arena.relatorio();

        System.out.println("================================");
    }
}
