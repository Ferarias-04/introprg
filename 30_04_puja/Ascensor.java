/*
    Fernanda Arias 18/03/2026
    Incrementarem el pis en el 
    que es troba l'ascensor en 1
*/
   
    public class Ascensor {
    int pis = -1;
    public static void puja(Ascensor ascensor) {
        ascensor.pis = ascensor.pis +1;
    }
    public static void main(String[] args){
        Ascensor ascensor;
        ascensor = new Ascensor();
        System.out.println("L'ascensor inicialment està a la planta " + ascensor.pis);
        puja(ascensor);
        System.out.println("L'ascensor finalment està a la planta " + ascensor.pis);
    }
}
