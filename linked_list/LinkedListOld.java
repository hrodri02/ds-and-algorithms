package linked_list;

public class LinkedListOld {
  // 1: replace static keyword with private
  // We used static because we were creating nodes in main which is static
  // if we did not use static in this inner class we would need an instance
  // of the outer class to create an instance of the inner class
  static class Node {
    int num;
    Node next;

    public Node(int num) {
      this.num = num;
    }
  }
  
  // 2: create a private property to hold the head of the linked list

  // 3: move the main method to a test class
  public static void main(String[] args) {
    Node head = null;
    head = insertBack(head, 1);
    head = insertBack(head, 2);
    printLL(head);
  }

  // 4: refactor to not take head parameter or return Node
  static Node insertBack(Node head, int num) {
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
    // this line can be removed 
    return head;
  }
 
  // 5: refactor to override toString method
  static void printLL(Node head) {
    for (Node cursor = head; cursor != null; cursor = cursor.next)
      System.out.print(cursor.num + " ");
    System.out.println();
  }
}
