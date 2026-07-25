package map;

public class Map<K, V> {
    private class Entry {
      K key;
      V value;
      boolean isDeleted;
      
      public Entry(K key, V value) {
          this.key = key;
          this.value = value;
          this.isDeleted = false;
      }
    }
    // Your map's underlying storage is an array of these entries:
    private Entry[] entries;
    private int size;
    private int cap;

    @SuppressWarnings("unchecked")
    public Map() {
      this.size = 0;
      this.cap = 10; 
      this.entries = (Entry[]) new Map.Entry[cap];
    }
    
    /*
    public void put(K key, V value) {
      double loadFactor = (double) size / cap;
      System.out.printf("load factor: %.2f\n", loadFactor);
      if (loadFactor >= 0.5) {
        rehash(2 * cap);
      }

      int index = hash(key);
      System.out.printf("key = %s, initial index = %d\n", key, index);
      // if position is taken
      int offset = 0;
      while (entries[(index + offset) % cap] != null && !entries[(index + offset) % cap].isDeleted) {
        Entry entry = entries[(index + offset) % cap];
        if (entry.key == key) {
          entry.value = value;
          return;
        }
        // linear probing
        offset++;
        System.out.println("new index: " + ((index + offset) % cap));
      }
      int finalIndex = (index + offset) % cap;
      System.out.printf("key = %s, final index = %d\n", key, finalIndex);
      entries[finalIndex] = new Entry(key, value);
      size++;
    }
    */

    public void put(K key, V value) {
      double loadFactor = (double) size / cap;
      if (loadFactor >= 0.5) {
        rehash(2 * cap);
      }

      int index = hash(key);
      // if position is taken
      int i = 0, offset = 0, finalIndex = (index + offset) % cap;
      while (entries[finalIndex] != null) {
        Entry entry = entries[finalIndex];
        if (entry.key == key) {
          entry.value = value;
          if (entry.isDeleted) {
            entry.isDeleted = false;
            size++;
          }
          return;
        }
        // quadratic probing
        i++;
        offset = i * i;
        finalIndex = (index + offset) % cap;
      }
      entries[finalIndex] = new Entry(key, value);
      size++;
    }
    
    /*
    public V get(K key) {
      int index = hash(key);
      int offset = 0;
      System.out.printf("key = %s, initial index = %d\n", key, index);
      while (entries[(index + offset) % cap] != null) {
        Entry entry = entries[(index + offset) % cap];
        if (entry.key == key) {
          break;
        }
        // linear probing
        offset++;
        System.out.println("new index: " + ((index + offset) % cap));
      }
      int finalIndex = (index + offset) % cap;
      System.out.printf("key = %s, final index = %d\n", key, finalIndex);
      
      Entry entry = entries[(index + offset) % cap];
      return (entry == null || entry.isDeleted)? null : entry.value;
    }
    */
    
    public V get(K key) {
      int index = hash(key);
      int i = 0, offset = 0, finalIndex = (index + offset) % cap;
      System.out.printf("key = %s, initial index = %d\n", key, index);
      Entry entry = entries[finalIndex];
      while (entries[finalIndex] != null) {
        entry = entries[finalIndex];
        if (entry.key == key) {
          break;
        }
        // quadratic probing
        i++;
        offset = i * i;
        finalIndex = (index + offset) % cap;
        System.out.println("new index: " + finalIndex);
      }
      System.out.printf("key = %s, final index = %d\n", key, finalIndex);
      
      return (entry == null || entry.isDeleted)? null : entry.value;
    }
    
    /* 
    public V remove(K key) {
      double loadFactor = (double) size / cap;
      if (loadFactor <= 0.25) {
        rehash(cap / 2);
      }

      int offset = 0;
      int index = hash(key);
      while (entries[(index + offset) % cap] != null) {
        Entry entry = entries[(index + offset) % cap];
        if (!entry.isDeleted && entry.key == key) {
          entry.isDeleted = true;
          size--;
          return entry.value;
        }
        offset++;
      }

      return null;
    }
    */

    public V remove(K key) {
      double loadFactor = (double) size / cap;
      if (loadFactor <= 0.25) {
        rehash(cap / 2);
      }

      int index = hash(key);
      int i = 0, offset = 0, finalIndex = (index + offset) % cap;
      while (entries[finalIndex] != null) {
        Entry entry = entries[finalIndex];
        if (!entry.isDeleted && entry.key == key) {
          entry.isDeleted = true;
          size--;
          return entry.value;
        }
        i++;
        offset = i * i;
        finalIndex = (index + offset) % cap;
      }

      return null;
    }
    
    public int size() {
      return size;
    }

    public boolean isEmpty() {
      return size == 0;
    }
    
    private int hash(K key) {
      if (key == null) return 0;
      return Math.abs(key.hashCode()) % cap;
    }

    @SuppressWarnings("unchecked")
    private void rehash(int newCap) {
      int oldCap = cap;
      cap = newCap;
      Entry[] newEntries = (Entry[]) new Map.Entry[cap];

      for (int i = 0; i < oldCap; i++) {
        Entry entry = entries[i];
        if (entry != null) {
          int index = hash(entry.key);
          // if position is taken
          int j = 0, offset = 0, finalIndex = (index + offset) % cap;
          while (newEntries[finalIndex] != null) {
            // quadratic probing
            j++;
            offset = j * j;
            finalIndex = (index + offset) % cap;
          }
          newEntries[finalIndex] = entry;
        }
      }
      
      entries = newEntries;
    }

    @Override
    public String toString() {
      StringBuilder sb = new StringBuilder();
      for (int i = 0; i < cap; i++) {
        Entry entry = entries[i];
        sb.append(i + ": ");
        if (entry != null)
          sb.append(entry.key + " = "  + entry.value + ", isDeleted = " + entry.isDeleted);
        sb.append("\n");
      }
      return sb.toString();
    }
}
