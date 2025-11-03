import java.util.Stack;

public class SMain {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<Integer>();  // object name in lowercase

        for (int i = 0; i < 10; i++)
            stack.push(i);  // push() is lowercase

        System.out.println(stack.pop() + ",");
        System.out.println(stack.pop() + ",");
        System.out.println(stack.pop() + ",");
    }
}
