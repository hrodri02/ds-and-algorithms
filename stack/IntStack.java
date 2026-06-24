package stack;
// import java.util.ArrayList;
// import java.util.List;
import java.util.EmptyStackException;

public class IntStack {
  private int[] arr;
  //private List<Integer> list;
  private int top;
  private int cap;
  
  public IntStack() {
    cap = 4;
    arr = new int[cap];
    // list = new ArrayList<>();
    top = 0;
  }

  // T(n) = O(n)
  // S(n) = O(2 *n) = O(n)
  public int push(int e) {
    if (top == cap) {
      cap *= 2;
      int[] newArr = new int[cap];
      for (int i = 0; i < arr.length; i++) 
        newArr[i] = arr[i];
      arr = newArr;
    }
    arr[top++] = e;
    return e;
    // list.add(e);
    // return e;
  }
  
  // T(n) = O(n)
  // S(n) = O(n/2) or O(n) = O(n)
  public int pop() {
    if (top == 0)
      throw new EmptyStackException();

    int e = arr[top - 1];
    top--;
    
    // resize when arr is 25% full or less
    double percentFull = (double) top / cap;
    if (percentFull <= 0.25) {
      cap /= 2;
      int[] newArr = new int[cap];
      for (int i = 0; i < top; i++) {
        newArr[i] = arr[i];
      }
      arr = newArr;
    }

    return e;
  }
  
  public int peek() {
    if (top > 0)
      return arr[top - 1];
    throw new EmptyStackException();
  }

  public boolean isEmpty() {
    return top == 0;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < cap; i++) {
      int num = arr[i];
      sb.append(num);
      String suffix = (i == top)? "(top) " : " ";
      sb.append(suffix);
    }
    return sb.toString();
    // return list.toString();
  }
}
