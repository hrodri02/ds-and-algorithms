package linked_list;

public class TestLL {
  public static void main(String[] args) {
    LinkedList linkedList1 = new LinkedList();
    linkedList1.insertBack(1);
    linkedList1.insertBack(2);
    linkedList1.insertBack(3);
    // there is a println() that takes an Object
    // when an Object is passed the object's toString() is called
    // every class inherits from Object, so a LL is an Object.
    // Finally, since we overrode the toString(), println()
    // will use that one
    System.out.println(linkedList1);
    linkedList1.insertAfterNum(3, 5);
    System.out.println(linkedList1);
    linkedList1.insertAfterNum(3, 6);
    System.out.println(linkedList1);
    linkedList1.insertAfterNum(7, 6);
    System.out.println(linkedList1);
   
    LinkedList linkedList2 = new LinkedList();
    linkedList2.insertFront(0);
    linkedList2.insertFront(1);
    System.out.println(linkedList2);
  }  
}
