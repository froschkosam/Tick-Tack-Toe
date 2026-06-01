package Model;

import java.util.ArrayList;

public class Json_Save {
   private final ArrayList list;
   private final int runde;
   private final int spieler;
   public Json_Save(ArrayList list , int runde, int spieler){
      this.list = list;
      this.runde = runde;
      this.spieler = spieler;


   }

   public ArrayList getList() {
      return list;
   }

   public int getRunde() {
      return runde;
   }

   public int getSpieler() {
      return spieler;
   }
}
