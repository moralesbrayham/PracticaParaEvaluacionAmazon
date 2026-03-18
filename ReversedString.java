import java.util.Scanner;
public class ReversedString {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String word = sc.nextLine();
        //suppose my input word is : String

        String reversed = "";  // First we assign empty variable to store our reversed word

        for(int i = word.length()-1; i >=0; i--){    //we iterate in reverse through the indexes of our String
            reversed += word.charAt(i);              //We assign the letters of our word from last to first by updating our variable in each loop
        }
                                                     
        System.out.println(reversed);               //we print our reversed word to our console
            
     sc.close();

    }
}