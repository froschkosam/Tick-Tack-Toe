

import Model.Spieler;

import java.io.FileNotFoundException;

import static Logic.Feldauswahl.feld_auswahl;

import static Logic.Read_from_File.readCSVFile;
import static Logic.Spielerwechsel.spieler_wechsel;
import static Logic.Validation.validation;
import static UI.Spielfeld.startaufstellung;
import static UI.Spielfeld_print.spielfeld_zeichnen;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {

       Spieler spieler = new Spieler(1) ;
       boolean gueltig = false;
       int runde = 0;
       int zug = spieler.getZug();
       startaufstellung();
       int[] ans  = readCSVFile(runde, spieler.getZug());
       runde = ans[0];
       zug = ans[1];
       spieler.setZug(zug);
       spielfeld_zeichnen();


      while (!gueltig) {
          feld_auswahl(spieler.getZug(), runde);
          spielfeld_zeichnen();
          gueltig = validation(spieler.getZug());
          spieler_wechsel(spieler);
          runde = runde +1;
          if (runde >= 9){
              if (!gueltig ){
                  System.out.println("Unentschieden");
              }
              break;


          }








      }








    }
}

