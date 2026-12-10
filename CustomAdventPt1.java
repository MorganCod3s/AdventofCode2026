import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class CustomAdventPt1 {
    public static void main(String[] args) {
        ArrayList<String> fileData = getFileData("data");
        int answer = 0;
        for (int i = 0; i < fileData.size(); i++) {
            answer += getWage(fileData.get(i));
        }
        System.out.println(answer);

    }

    public static int getWage(String data) {
         int totalElfPay = 0;
             for (int j = 0; j < data.length(); j++){
                if (j == 0 || j == 1 || j == 10 || j == 11){
                    if ((Character.getNumericValue(data.charAt(j))) == 0){
                        totalElfPay += 0; 
                    } else {
                        totalElfPay += (2 * Character.getNumericValue(data.charAt(j))) + 40;
                    }
                } else {
                    totalElfPay += 20; 
                }
        }
       //System.out.println(totalElfPay);
	  return totalElfPay;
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
        } catch (FileNotFoundException e) {
            return fileData;
        }
    }
}


