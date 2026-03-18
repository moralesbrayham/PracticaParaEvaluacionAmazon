import java.util.Scanner;
public class EvenNumbers {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number");
        int in = scanner.nextInt();
        
        int count = 0;
        
        for(int i = 1; i <= in; i++){
            if(i % 2 == 0){
                System.out.println(i);
                count++;
            }
            
        }
        
        System.out.println("Total of even numbers: " + count);
    
        scanner.close();
    }
}
