package stack;

public class TestIntLLStack {
  public static void main(String[] args) {
    IntLLStack stack = new IntLLStack();
    stack.push(1);
    stack.push(2);
    stack.push(3);
    stack.push(4);
    System.out.println(stack);
    stack.push(5);
    System.out.println(stack);
    System.out.println("is stack empty: " + stack.isEmpty());
    System.out.println("top: " + stack.peek());
    
    stack.pop();
    System.out.println(stack);
    System.out.println("top: " + stack.peek());
    stack.pop();
    System.out.println(stack);
    stack.pop();
    System.out.println(stack);
    stack.pop();
    System.out.println(stack);
    stack.pop();
    System.out.println(stack);
    
    System.out.println("is stack empty: " + stack.isEmpty());

    // uncomment either to test EmptyStackException is thrown
    // stack.peek();
    // stack.pop();    
  }
}