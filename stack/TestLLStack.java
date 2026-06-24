package stack;

public class TestLLStack {
  public static void main(String[] args) {
    LLStack stack = new LLStack();
    stack.push(1);
    stack.push(2);
    stack.push(3);
    stack.push(4);
    System.out.println(stack);
    int top = stack.pop();
    System.out.println("top = " + top + ", stack = " + stack);
    top = stack.pop();
    System.out.println("top = " + top + ", stack = " + stack);
    top = stack.pop();
    System.out.println("top = " + top + ", stack = " + stack);
    top = stack.pop();
    System.out.println("top = " + top + ", stack = " + stack);
    top = stack.pop();
  }
}
