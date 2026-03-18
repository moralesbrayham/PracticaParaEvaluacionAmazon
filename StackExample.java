import java.util.Stack;

public class StackExample {

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        
        stack.push(1);
        stack.push(2);
        stack.push(3);

        System.out.println(stack.pop()); //3
        System.out.println(stack.peek());//2

        Stack<Integer> stack2 = new Stack<>();

        stack2.push(4);
        stack2.push(5);
        stack2.push(6);

        System.out.println(stack2.pop());//6
        System.out.println(stack2.pop());//5
        System.out.println(stack2.peek());//shows 4
        
    }
    
}
