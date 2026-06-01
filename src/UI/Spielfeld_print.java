package UI;

import static UI.Spielfeld.spielfeldliste;

public class Spielfeld_print {

    public static void spielfeld_zeichnen() {


        int counter = 0;
        int index = 0;
        while (counter != 3) {
            System.out.println("  " + "   " + "  " + "|" + "  " + "   " + "  " + "|" + "  " + "   " + "  ");
            System.out.println("   " + spielfeldliste.get(index).getSpieler() + "   " + "|" + "   " + spielfeldliste.get(index + 1).getSpieler() + "   " + "|" + "   " + spielfeldliste.get(index + 2).getSpieler() + "   ");

            counter = counter + 1;
            index = index + 3;
            if (index == 9) {
                System.out.println("  " + "   " + "  " + "|" + "  " + "   " + "  " + "|" + "  " + "   " + "  ");
                break;
            } else {
                System.out.println("__" + "___" + "__" + "|" + "__" + "___" + "__" + "|" + "__" + "___" + "__");
            }
        }


    }
}
