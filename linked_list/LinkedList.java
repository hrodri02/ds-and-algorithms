package linked_list;

public class LinkedList<T> {
  private class Node {
    T num;
    Node next;

    public Node(T num) {
      this.num = num;
    }
  }

  private Node head;

  public LinkedList() {
    head = null;
  }

  public void insertBack(T num) {
    Node newNode = new Node(num);
    if (head == null) {
      head = newNode;
    }
    else {
      Node cursor = head;
      while (cursor.next != null) 
        cursor = cursor.next;
      cursor.next = newNode;  
    }
  }

  public void insertFront(T num) {
    Node newNode = new Node(num);
    newNode.next = head;
    head = newNode;
  }

  public void insertAfterNum(T num, T newNum) {
    Node cursor = head;
    while (cursor != null) {
      if (cursor.num == num) {
        break;
      }
      cursor = cursor.next;
    }

    if (cursor != null) {
      Node newNode = new Node(newNum);
      Node tmp = cursor.next;
      cursor.next = newNode;
      newNode.next = tmp;
    }
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder(); 
    for (Node cursor = head; cursor != null; cursor = cursor.next) {
      sb.append(cursor.num);
      sb.append(" ");
    }
    return sb.toString();
  }
}