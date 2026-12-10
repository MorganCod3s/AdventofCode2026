import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CustomAdventPt2 {
    public static void main(String[] args) {
        String allElfHours = "";    
        String elfHours = "";
            for (int line = 0; line < 1000; line++){
                elfHours = "";
                for(int digits = 0; digits < 12; digits++){
                    String digit = Integer.toString(((int)(Math.random()* 8)) + 1); 
                    elfHours += digit;
                }
                allElfHours += elfHours + "\n";
            }
       String javaCode = allElfHours;

        try {
            // Creates HelloWorld.java in your project's root directory
            Files.writeString(Path.of("data"), javaCode);
            System.out.println("Java file created successfully.");
        } catch (IOException e) {
            e.printStackTrace();        
        }
            
    }
}