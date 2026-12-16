public class Barbaro extends Personagem {

   // Atributo próprio do bárbaro
   private int furia;
   
   // Vida inicial (nivel, 70 + nivel * 10) e defesa (4) são atributos fixos da classe guerreiro
   public Barbaro(String nome, int nivel, int furia){
      super(nome, nivel, 70 + nivel * 10, 4);
      this.furia = furia;
   }

   public int getFuria() {
      return furia;
   }

    // Dano do ataque específico da classe
    @Override
    public int calcularDano() {
    int danoBase = getNivel() * 2 + furia * 3;
    // Dobra apenas quando a vida está abaixo da metade
      if (getVida() * 2 < getVidaInicial()) {
            System.out.println(getNome() + " ataca com toda sua fúria! (Dano dobrado)");
         return danoBase * 2;
      }
      System.out.println(getNome() + " ataca ferozmente!");
      return danoBase;
   }

   @Override
   public String toString() { 
      return "Bárbaro | " + super.toString() + " | Fúria: " + furia;
   }
}