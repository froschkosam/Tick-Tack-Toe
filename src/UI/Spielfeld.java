package UI;

import Model.Feld;

import java.util.ArrayList;

public class Spielfeld {
    public static ArrayList<Feld> spielfeldliste = new ArrayList<>();


    public static void startaufstellung()
    {
        int counter = 0;
        while (counter != 9 ){

            String nummer = String.valueOf(counter+1);

            spielfeldliste.add(counter, new Feld( nummer));

            counter =counter+ 1;
        }
    }

}

