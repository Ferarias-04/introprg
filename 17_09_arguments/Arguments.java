/*Fernanda Arias 2/2/2026 activitat 17_09, consisteix en fer un programa que analitzi els arguments que es passen per la línia de comandes i distingeixi si són o no enters.*/

    public class Arguments {
        public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Cap argument");
            return;
        }

        for (int i = 0; i < args.length; i++) {
            String text = args[i];

            if (UtilString.esEnter(text)) {
                System.out.println("[" + i + "] \"" + text + "\": és enter");
            } else {
                System.out.println("[" + i + "] \"" + text + "\": no és enter");
            }
        }
    }
}

