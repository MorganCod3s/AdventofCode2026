package Day2;
public class main{
    public static int calculateDistance(String str, String start, String end){
        int startInd = str.indexOf(start);
        int endInd = str.indexOf(end);
        int distance = endInd - startInd;
        return distance;
    }
    public static void main(String[] args) {
        String input = "roygbv";
        String program = "oroyoooyooroooryoyyrryryyoyoyovvrroooggogyygvooyyvgogoyvrogogooryvygyvoovogoygorogoggoovyyvgryryvovroooyvyoorvgyogryyyoyyvvogvgyoyyoogvgroyoyogyroogovyoogooyrvoggyrgyrgygyyrgogovggyovoooovrgvooogovoooyyvyovvyoroyygvrororrvoovovyryovoooyygoyvgggyyrvyoyvyoogovyyryrvgyyoovovoroooyovoyrovryyvoogooyggyvgryyvoyrgoyogvoovvgygryvyoyvoyoogygvryoogyoryyygoygvyvvoyyoyooryyovorvorooyoyoyooorvooogooryygygoooyvogovyovyooygrroyorvryvooyroyvgoyovyvygorrrvvgooygyyyyvvoogovyyyoyyrvvyyvyoyroorgyoyovyoovyvvogyyyyoyogvovrvgyryvooyvyyovgoroyvyooovoyvyyorvrroyryvyyoooovogyvvvoggyorovooyyovyrgyvyvyyvyyyoovoovrgooooovorvyyyooorroogggyyygoyoygyyvgyygyrovygyvorroovvooooooyyvyvoygryrogvoyvvoovgoyoyovvorooyovoyoyovyvyovrogogrooyvvgyvoyyyrgyrovrovgooyorygvoyooyoovygyroryvyovrooyvooyyrvrorvogyyoorgyvvyyyoryyrrygvrvovyvvroyoggvyrrovggggyyoogooggovyooyoroyyrvroyoovoyorogvyvyoryyroooogogyogyovogryygovroyvgoorryyvgygyoygoog";
       // int OldWP = 0;
       // int indWP = 0;
       // int distance = 0;
       // int totalDistance = 0;

       // for (int i = 0; i < program.length(); i++){
        //    OldWP = indWP;
        //    String charWP = program.substring(i,i+1);
        //    indWP = input.indexOf(charWP);
        //    distance = (indWP - OldWP + input.length()) % input.length();
        //    totalDistance += distance;
        // }
        // System.out.println(totalDistance);
        int totalDistance = 0;
        for (int i = 0; i+2 < program.length(); i++){
            String starting = program.substring(i, i+1);
            String next = program.substring(i+1, i+2);
            int distance = calculateDistance(input, starting, next);
            totalDistance += distance;
        }
        System.out.println(totalDistance);
    
    }
}

