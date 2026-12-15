import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;


public class task1{
    public static void main(String[] args){
        
                Character[] arr = {'r', 'o', 'y','g', 'b','v'};

        File newFile = new File("input.txt");
        
        String val = null;

        try(Scanner reader = new Scanner(newFile)){

            while(reader.hasNextLine()){

                val = reader.nextLine();

            }

        }catch(FileNotFoundException e){
            System.out.println(e.getMessage());
        }

        int distance = 0;


        int pos=0;
        int startIndex = 0;

        while(pos < val.length() ){

            int nextIndex = 0;

            for(int i =0;i < arr.length; i++){

                if(val.charAt(pos) == arr[i]){
                    nextIndex = i;
                }
            }

            System.out.println(nextIndex);

            int temp = nextIndex - startIndex;

            if(temp == 0){
                temp = 6;
            }else if(temp < 0){
                temp = 6 - Math.abs(temp);
            }

            distance += temp;


            pos++;
            startIndex = nextIndex;
        }

        System.out.println(distance);
    }
}