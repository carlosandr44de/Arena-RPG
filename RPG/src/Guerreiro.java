public class Guerreiro extends Personagem {

   // Atributo próprio do guerreiro
   private int forca;

   // Vida inicial (60 + nivel * 10) e defesa (8) são fixas da classe guerreiro
   public Guerreiro(String nome, int nivel, int forca){
      super(nome, nivel, 60 + nivel * 10, 8);
      this.forca = forca;
   }

   public int getForca() {
      return forca;
   }

   // Dano do ataque específico da classe 
   // É sobreescrito ao calcularDano() na classe personagem
   // Contém mensagens específicas para cada ataque e o valor do dano
   @Override
   public int calcularDano() {
      System.out.println(getNome() + " ataca com braveza!");
      return getNivel() * 2 + forca * 3;
   }

   @Override
   public String toString() { 
      return "Guerreiro | " + 
      super.toString() +
      " | Força: " + forca;
   }
}