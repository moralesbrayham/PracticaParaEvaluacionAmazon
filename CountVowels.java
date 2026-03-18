import java.util.Scanner;

public class CountVowels {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        String word = scanner.nextLine();

        word = word.toLowerCase();

        int count = 0;
        
        for(int i = 0; i < word.length(); i++){
            char c = word.charAt(i);

            if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                count ++;
            }

            //Or we can evaluate with a switch instead of an if
            /*switch(c){
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    count ++;
                    break;
            }*/
        }

        System.out.println(count);

        scanner.close();
    }
}