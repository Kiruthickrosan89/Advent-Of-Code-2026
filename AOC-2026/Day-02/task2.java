import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class task2 {
    

    public static void main(String[] args){

        Character[] arr = {'r', 'o', 'y','g', 'b','v'};

        File newFile = new File("input.txt");

        String val = null;

        try( Scanner reader = new Scanner(newFile)){

            while(reader.hasNextLine()){
                val = reader.nextLine();
            }

        }catch(FileNotFoundException e){
            System.out.println(e);
        }


        HashMap < Character, Integer > count =new HashMap<>(6);

        for(int i = 0; i < val.length(); i++ ){
            count.put(val.charAt(i), count.getOrDefault(val.charAt(i), 0)+1);
        }

        // for(int j =0; j < 6; j++){
        //     System.out.println(arr[j] +" ->"+count.get(arr[j]));
        // }


        int curr = 0;
        int k =0;

        int distance = 0;


        int check=0;

        while(k < val.length()){

            int maxVal = 0;
            int maxKey = 0;


            System.out.println(++check);

            for(int i =0; i < 6; i++){
                
                int temp = curr - i ;

                if(temp <= 0 ){
                    temp = 6 - Math.abs(temp);
                }

                if(temp > maxVal  && count.getOrDefault(arr[i], 0) > 0){
                    maxVal = temp;
                    maxKey = i;
                }

            }

            count.put(arr[maxKey],count.get(arr[maxKey])-1);

            distance += maxVal;

            k++;

            curr = maxKey;

        }

        System.out.println("Distance ="+distance);

    }

}
