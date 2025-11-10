/* Fernanda Arias 8/11/2025 Activitat 13_14 Troba el més pròxim*/

    public class TrobaMesProxim {
        public static void main(String[] args) {
        int ancora;
        int valor;
        int mesProxim = 0;
        int distanciaMinima = Integer.MAX_VALUE;
        boolean hiHaPositius = false;

        System.out.println("Introdueix l'àncora");
        ancora = Integer.parseInt(Entrada.readLine());

        if (ancora <= 0) {
            System.out.println("Àncora no vàlida");
        } else {
            System.out.println("Introdueix un valor");
            valor = Integer.parseInt(Entrada.readLine());

            while (valor >= 0) {
                hiHaPositius = true;

                int diferencia = valor - ancora;
                int distancia;
                if (diferencia < 0) {
                    distancia = -diferencia;
                } else {
                    distancia = diferencia;
                }

                if (distancia < distanciaMinima ||
                   (distancia == distanciaMinima && valor < mesProxim)) {
                    distanciaMinima = distancia;
                    mesProxim = valor;
                }

                System.out.println("Introdueix un valor");
                valor = Integer.parseInt(Entrada.readLine());
            }

            if (hiHaPositius) {
                System.out.println("El valor introduït més pròxim a " + ancora + " és " + mesProxim);
            } else {
                System.out.println("No s'ha introduït cap valor positiu");
            }
        }
    }
}

