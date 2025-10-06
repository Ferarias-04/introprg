/*
* En aquest exemple practicarem if/else
*/
public class introIf{
   public static void main(String[] args){
      boolean faSol = false;
      
      System.out.println("Avui fa sol: " + faSol);
      // si fa sol -> "Quin bon dia que fa"
      // no fa sol -> "Quin dia més gris"
      
      if (faSol == true) {
          System.out.println("Quin bon dia que fa!");
       
      }
      //dau
      //1 "Has perdut"
     // 2 "Mala sort, perds igualment"
     // 3 "Has guanyat, ets un campió!"
     
     System.out.println("LLancem el dau. Entra resultat:");
     int dau = Integer.parseInt(Entrada.Readline());
      if (dau== 1) {
        System.out.println("Has perdut");
      }else{
          if (dau== 2){
             System.out.println("Mala sort, perds igualment");
          }
          if (dau == 3){
               System.out.println("Has guanyat, ets un campió!");
          }
      }
    }      
      
      
      
}


