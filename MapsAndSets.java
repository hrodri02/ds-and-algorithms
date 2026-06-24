import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MapsAndSets {
  // ["a", "b", "a", "b", "a", "c"] -> {"a"=3, "b"=2, "c"=1}
  // static Map<String, Integer> getWordFrequencies(String[] words) {

  // }

  // word puede tener letras mayusculas y minusculas solamente
  // "Lalo" -> 3
  // "" -> 0
  // static int getNumUniqueCharacters(String word) {

  // }

  public static void main(String[] args) {
    // create a map
    Map<String, Integer> map = new HashMap<>();
    // print it
    System.out.println(map);
    
    // T(n) = O(1) amortized (discuss after LL)
    map.put("hi", 10);
    // add key, value pair (compare to inserting into an arr)
    map.put("bye", 4);
    System.out.println(map);
    // add key, value pair
    // print map
    
    // T(n) = O(1)
    // get value for first key
    // print value
    Integer valHi = map.get("hi");
    System.out.println(valHi);
    
    // get value for non-existent key
    
    // T(n) = O(1)
    // use containsKey for valid and invalid key
    // print value (then use in if/statement)
    boolean has = map.containsKey("chua");
    if (has) {
      Integer val = map.get("chau");
      System.out.println(val);
    }
    // T(n) = O(1) amortized
    // remove a key,value pair
    map.remove("hi");
    System.out.println(map);
    // print map
    // print size of map
    int size = map.size();
    System.out.println(size);
    
    // create a set
    Set<Character> set = new HashSet<>();
    System.out.println(set);
    // print it

    // add a key
    set.add('a');
    set.add('a');
    System.out.println(set);
    // add the same key
    // print it

    // use contains on a valid and invalid key
    boolean hasB = set.contains('b');
    System.out.println(hasB);
    
    // remove a key
    
    // print size of set
  }  
}
