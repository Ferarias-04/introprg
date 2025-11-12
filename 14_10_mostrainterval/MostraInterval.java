/* Fernanda Arias 12/11/2025 Activitat 14_10 Enters dins d'un interval, farem un programa on demanarem dos valors i mostrarà tots els enters que hi ha entre el primer i el segon. */
    
    public class MostraInterval {
        public static void main(String[] args) {
        System.out.println("inici?");
        int inici = Integer.parseInt(Entrada.readLine());
        System.out.println("final?");
        int fi = Integer.parseInt(Entrada.readLine());

        if (inici <= fi) {
            for (int valor = inici; valor <= fi; valor = valor + 1) {
                System.out.println(valor);
            }
        } else {
            for (int valor = inici; valor >= fi; valor = valor - 1) {
                System.out.println(valor);
            }
        }
    }
}

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    /*
        } else {
            for (int valor = inici; valor >= fi; valor = valor - 1) {
                System.out.println(valor);
            }
        }
    }
}
*/

