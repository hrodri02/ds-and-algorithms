package stack;

import java.util.EmptyStackException;

public class IntLLStack
{
  private class Node {
    int num;
    Node next;

    public Node(int num) {
      this.num = num;
    }
  }

  private Node top;

  public IntLLStack() {
    top = null;
  }

  public int push(int e) {
    Node node = new Node(e);
    node.next = top;
    top = node;
    return e;
  }
  
  public int pop() {
    if (top == null)
      throw new EmptyStackException();

    Node tmp = top;
    top = top.next;
    tmp.next = null;
    return tmp.num;
  }
  
  public int peek() {
    if (top == null)
      throw new EmptyStackException();

    return top.num;
  }

  public boolean isEmpty() {
    return top == null;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    for (Node cursor = top; cursor != null; cursor = cursor.next) {
      sb.append(cursor.num);
      sb.append(" ");
    }
    
    return sb.toString();
  }
}