import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class Task1 {
    public static void main(String[] args) {
        File myFile = new File("input1.txt");
        HashMap<Integer, Integer> Frequency = new HashMap<>();

        try (Scanner reader = new Scanner(myFile)){
            while (reader.hasNextLine() ){

                int val = reader.nextInt();

                Frequency.put(val,Frequency.getOrDefault(val,0)+1);
                

            }
        }catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }


        LinkedHashMap<Integer, Integer> sorted = new LinkedHashMap<>();

        Frequency.entrySet().stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
            .forEach(entry -> sorted.put(entry.getKey(), entry.getValue()));



        List<Integer> keyList = new ArrayList<>(sorted.keySet());
        int result = 1;

        for(int i =0; i<3; i++){
            result *= keyList.get(i);
        }

        System.out.println(result);
    }
}