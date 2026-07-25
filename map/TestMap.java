package map;

public class TestMap {
  public static void main(String[] args) {
    Map<String, Integer> map = new Map<>();
    map.put("hello", 16);
    map.put("hi", 18);
    map.put("hey", 20);
    map.put("bye", 13);
    map.put("good morning", 23);
    System.out.println(map);
    map.put("good night", 45);
    System.out.println(map);
    map.put("good afternoon", 99);
    map.put("good bye", 100);
    // System.out.println(map);
    
    // System.out.println(map.get("good bye"));
    
    // map.remove("good night");
    // System.out.println(map);
    // map.put("good bye", 101);
    // System.out.println(map);
    // map.remove("good bye");
    // System.out.println(map);
    
    // System.out.println(map.get("good bye"));
    // map.put("good bye", 102);
    // System.out.println(map.get("good bye"));
  }
  
}
