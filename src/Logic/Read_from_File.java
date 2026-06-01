package Logic;

import Model.Json_Save;
import com.google.gson.Gson;

import java.io.*;
import java.util.Objects;
import java.util.Scanner;

import static UI.Spielfeld.spielfeldliste;

public class Read_from_File {
    public static int[] readCSVFile(int runde, int zug) throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        System.out.println("Möchtest du ein Spielladen Laden (Y/N). ");
        String eingabe = input.next();
        if (Objects.equals(eingabe, "Y")) {
            Gson gson = new Gson();
            Reader reader = new FileReader("Save.json");
            Json_Save save = gson.fromJson(reader, Json_Save.class);

            int counter = 0;
            while(counter <=8)
            {
                spielfeldliste.get(counter).setSpieler((String) save.getList().get(counter));
                counter = counter + 1;
            }
            runde = save.getRunde();
            zug = save.getSpieler();
        }

        int[] ans = new int[2];
        ans[0] = runde;
        ans[1] = zug;
        return ans;
    }
}




