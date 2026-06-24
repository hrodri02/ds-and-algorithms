package stack;

import java.util.EmptyStackException;

public class LLStack {
  static class Node {
    int num;
    Node next;

    public Node(int num) {
      this.num = num;
    }
  }
  
  private Node top;
  
  public LLStack() {
    top = null;
  }

  /*
  push(3)
  2 -> 1
   */
  public int push(int e) {
    Node node = new Node(e);
    node.next = top;
    top = node;
    return e;
  }
  
  /*
  top, tmp ->1 -> 2
   */
  public int pop() {
    if (top == null)
      throw new EmptyStackException();
    int e = top.num;
    Node tmp = top;
    top = top.next;
    tmp.next = null;
    return e;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    for (Node cursor = top; cursor != null; cursor = cursor.next) {
      int num = cursor.num;
      sb.append(num);
      sb.append(" ");
    }
    return sb.toString();
  }
}
