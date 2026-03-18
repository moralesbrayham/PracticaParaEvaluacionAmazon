import java.util.Stack;

public class ParenthesesValidation {
    public static void main(String[] args){

          ParenthesesValidation obj = new ParenthesesValidation();

          String s = "()[]{}";

          System.out.println(obj.isValid(s));

    }
            public boolean isValid(String s){
            Stack<Character> stack = new Stack<>();

            for(char c : s.toCharArray()){
                // 1. Push the corresponding closing bracket onto the stack
                if (c == '('){
                    stack.push(')');
                }else if (c == '{'){
                    stack.push('}');
                }else if (c == '['){
                    stack.push(']');
                }

                // 2. If it's a closing bracket, check if it matches the top
                else if (stack.isEmpty() || stack.pop() != c){
                    return false;
                }

            }
            // 3. If stack is empty, all brackets were matched perfectly
            return stack.isEmpty();
        }
}
