package Logic;


import Model.Spieler;

public class Spielerwechsel {
    public static void spieler_wechsel(Spieler spieler) {
        if (spieler.getZug() == 1) {
            spieler.setZug(2);
        } else {
            spieler.setZug(1);
        }

    }
}
