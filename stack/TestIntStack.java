package stack;

public class TestIntStack{
  public static void main(String[] args) {
    IntStack stack = new IntStack();
    stack.push(1);
    stack.push(2);
    stack.push(3);
    stack.push(4);
    System.out.println(stack);
    stack.push(5);
    System.out.println(stack);
    
    stack.pop();
    System.out.println(stack);
    // TOOD: - push here, so they see element 5 gets overriden
    stack.pop();
    System.out.println(stack);
    stack.pop();
    System.out.println(stack);
    stack.pop();
    System.out.println(stack);
    stack.pop();
    System.out.println(stack);
    stack.pop();
  }
}
