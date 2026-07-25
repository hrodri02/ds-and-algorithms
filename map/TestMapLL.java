package map;

public class TestMapLL {
  public static void main(String[] args) {
    MapLL<String, Integer> map = new MapLL<>();
    map.put("hello", 16);
    map.put("hi", 18);
    map.put("hey", 20);
    map.put("bye", 13);
    map.put("good morning", 23);
    map.put("good night", 45);
    map.put("good afternoon", 99);
    map.put("good bye", 100);
    System.out.println(map);
    map.put("hi", 0);
    System.out.println(map);
    map.put("how are you?", 24);
    System.out.println(map.get("hi"));
    map.put("howdy sir", 101);
    map.put("hi there!", 32);
    map.put("Nice to meet you", 32);
    map.put("Where are you going", 32);
    System.out.println(map);
    
    map.remove("Nice to meet you");
    map.remove("bye");
    map.remove("good bye");
    
    map.remove("hola");
    System.out.println(map);
  }
}
