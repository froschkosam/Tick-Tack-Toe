package Logic;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;


import Model.Json_Save;
import com.google.gson.Gson;


import static UI.Spielfeld.spielfeldliste;


public class Save_to_File {
    public static void Save(int runde, int spieler) {
        ArrayList<Object> list = new ArrayList<>();
        int counter = 0;
        while (counter <= 8) {
            list.add(spielfeldliste.get(counter).getSpieler());
            counter = counter + 1;
        }

        Json_Save save = new Json_Save(list, runde, spieler);
        try {
            Gson gson = new Gson();
            String jsonArray = gson.toJson(save);
            BufferedWriter writer = new BufferedWriter(new FileWriter("Save.json"));
            writer.write(jsonArray);
            writer.close();


            System.out.println("saved!");

        } catch (Exception e) {
            System.out.println(e.getMessage() + ".");
        }

    }


}







