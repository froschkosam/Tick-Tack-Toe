package Logic;

import java.util.Objects;
import java.util.Scanner;

import static Logic.Save_to_File.Save;
import static UI.Spielfeld.spielfeldliste;


public class Feldauswahl {
    public static void feld_auswahl(int spieler, int runde) {
        Scanner input = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("Wähle dein Feld (1-9) oder (S)peichere. ");
                String eingabe = input.next();
                if (Objects.equals(eingabe, "S")) {
                    Save(runde, spieler);
                }

                int index = Integer.parseInt(eingabe);
                if (!((index < 1) || (index > 9))) {

                    String nummer = String.valueOf(index);
                    index = index - 1;

                    if (Objects.equals(spielfeldliste.get(index).getSpieler(), nummer)) {
                        if (spieler == 1) {
                            spielfeldliste.get(index).setSpieler("X");
                            break;
                        } else if (spieler == 2) {
                            spielfeldliste.get(index).setSpieler("O");
                            break;

                        }


                    } else {
                        System.out.println("Ungültige Eingabe ");
                    }
                } else {
                    System.out.println("Ungültige Eingabe ");
                }


            } catch (Exception ignored) {

            }


        }
    }
}
