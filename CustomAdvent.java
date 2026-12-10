import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class CustomAdvent {
    public static void main(String[] args) {
        
        //meant to calculate the total pay, with indices 0, 1, 10, and 11 in a line being overtime hours and the indices in between having a flat rate of $20
        int indElfPay = 0;
        int totalElfPay = 0;
        ArrayList<String> lines = getFileData("data");
        System.out.println(lines);
        for (int i = 0; i < lines.size(); i++){
           String str = lines.get(i);
           indElfPay = 0;
             for (int j = 0; j < str.length(); j++){
                if (j == 0 || j == 1 || j == 10 || j == 11){
                    if ((Character.getNumericValue(str.charAt(j))) == 0){
                        indElfPay += (2 * Character.getNumericValue(str.charAt(j))) + 40;
                    } else {
                        indElfPay += 0;
                    }
                } else {
                    indElfPay += 20; 
                }
                totalElfPay += indElfPay;
        }
        }
       System.out.println(totalElfPay);
    }
    public static ArrayList<String> getFileData(String fileName) {
        ArrayList<String> fileData = new ArrayList<String>();
        try {
            File f = new File(fileName);
            Scanner s = new Scanner(f);
            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (!line.equals(""))
                    fileData.add(line);
            }
            return fileData;
        }
        catch (FileNotFoundException e) {
            return fileData;
        }
    }
}