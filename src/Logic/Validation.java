package Logic;

import java.util.Objects;

import static UI.Spielfeld.spielfeldliste;

public class Validation {
    public static boolean validation(int spieler){
        int counter = 0;

        while (counter!= 3) {

            if ((Objects.equals(spielfeldliste.get(0).getSpieler(), spielfeldliste.get(1).getSpieler())) && (Objects.equals(spielfeldliste.get(0).getSpieler(), spielfeldliste.get(2).getSpieler()))){
                System.out.println("Spieler "+ spieler+ " hat gewonnen");
                return true;
            }
            else if ((Objects.equals(spielfeldliste.get(3).getSpieler(), spielfeldliste.get(4).getSpieler())) && (Objects.equals(spielfeldliste.get(3).getSpieler(), spielfeldliste.get(5).getSpieler()))){
                System.out.println("Spieler "+ spieler+ " hat gewonnen");
                return true;
            }
            else if ((Objects.equals(spielfeldliste.get(6).getSpieler(), spielfeldliste.get(7).getSpieler())) && (Objects.equals(spielfeldliste.get(6).getSpieler(), spielfeldliste.get(8).getSpieler()))){
                System.out.println("Spieler "+ spieler+ " hat gewonnen");
                return true;
            }
            else if ((Objects.equals(spielfeldliste.get(counter).getSpieler(), spielfeldliste.get(counter + 3).getSpieler())) && (Objects.equals(spielfeldliste.get(counter).getSpieler(), spielfeldliste.get(counter + 6).getSpieler()))){
                System.out.println("Spieler "+ spieler+ " hat gewonnen");
                return true;
            }
            else if ((Objects.equals(spielfeldliste.get(0).getSpieler(), spielfeldliste.get(4).getSpieler())) && (Objects.equals(spielfeldliste.get(0).getSpieler(), spielfeldliste.get(8).getSpieler()))){
                System.out.println("Spieler "+ spieler+ " hat gewonnen");
                return true;
            }
            else if ((Objects.equals(spielfeldliste.get(2).getSpieler(), spielfeldliste.get(4).getSpieler())) && (Objects.equals(spielfeldliste.get(2).getSpieler(), spielfeldliste.get(6).getSpieler()))){
                System.out.println("Spieler "+ spieler+ " hat gewonnen");
                return true;
            }
            counter = counter + 1;
        }

        return false;
    }



}
