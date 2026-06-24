import java.util.HashMap;
import java.util.Map;

class Sum {
    public static int sumRecursive(int[] list, int i) {
        if (i == list.length) return 0;
        return list[i] + sumRecursive(list, i + 1);
    }

    public static Map<String, Integer> getWordFrequencies(String[] words) {
        Map<String, Integer> map = new HashMap<>();
        for (String word : words) {
            int freq = 0;
            if (map.containsKey(word)) {
                freq = map.get(word);
            }
            map.put(word, freq + 1);
        }
        return map; 
    }

    public static void main(String[] args) {
        //System.out.println(sumRecursive(new int[]{10, 20, 30}, 0));
        // String[] words = {"apple", "banana", "apple", "cherry", "banana", "apple"};
        String[] words = {};
        Map<String, Integer> result = getWordFrequencies(words);
        System.out.println(result);
    }
}