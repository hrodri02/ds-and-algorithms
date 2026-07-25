package map;

public class MapLL<K, V> {
  private class Entry {
    K key;
    V value;
    Entry next;
    
    public Entry(K key, V value) {
      this.key = key;
      this.value = value;
      this.next = null;
    }
  }
    
  private int size;
  private int cap;
  private Entry[] entries;

  @SuppressWarnings("unchecked")
  public MapLL() {
    this.size = 0;
    this.cap = 10;
    this.entries = (Entry[]) new MapLL.Entry[cap];
  }

  public void put(K key, V value) {
    // float loadFactor = (float) size / cap;
    // if (loadFactor >= 0.75) rehash(cap * 2);

    int index = hash(key); 
    Entry head = entries[index];
    boolean found = false;
    for (Entry cursor = head; cursor != null; cursor = cursor.next) {
      if (cursor.key.equals(key)) {
        cursor.value = value;
        found = true;
        break;
      }
    }
    if (!found) {
      Entry newEntry = new Entry(key, value);
      newEntry.next = head;
      entries[index] = newEntry;
      size++;
    }
  }
  
  public V remove(K key) {
    float loadFactor = (float) size / cap;
    if (loadFactor <= 0.25) rehash(cap / 2);
    
    int index = hash(key);
    Entry entry = removeEntryInLL(index, key);
    return (entry == null)? null : entry.value;
  }

  private Entry removeEntryInLL(int index, K key) {
    Entry head = entries[index];
    if (head == null) return null;

    Entry entry = null;
    if (head.key.equals(key)) {
      entry = head;
      entries[index] = head.next;
    } else {
      boolean found = false;
      Entry cursor;
      for (cursor = head; cursor != null; cursor = cursor.next) {
        if (cursor.next != null && cursor.next.key == key) {
          found = true;
          break;
        }
      }
      if (found) {
        entry = cursor.next;
        cursor.next = cursor.next.next;
      } 
    }
    
    return entry;
  }
  
  public V get(K key) {
    int index = hash(key);
    for (Entry cursor = entries[index]; cursor != null; cursor = cursor.next) {
      if (cursor.key.equals(key)) {
        return cursor.value;
      }
    }
    return null;
  }
 
  @SuppressWarnings("unchecked")
  private void rehash(int newSize) {
    int oldCap = cap;
    cap = newSize;
    Entry[] newEntries = (Entry[]) new MapLL.Entry[cap];
    for (int i = 0; i < oldCap; i++) {
      Entry head = entries[i];
      for (Entry cursor = head; cursor != null; cursor = cursor.next) {
        int index = hash(cursor.key);
        Entry newEntry = new Entry(cursor.key, cursor.value);
        newEntries[index] = newEntry;
      }
    }
    entries = newEntries;
  }
  
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < cap; i++) {
      Entry head = entries[i];
      sb.append(i);
      sb.append(": ");
      for (Entry cursor = head; cursor != null; cursor = cursor.next) {
        sb.append(cursor.key);
        sb.append("->");
        sb.append(cursor.value);
        sb.append(", ");
      }
      sb.append("\n");
    }
    return sb.toString();
  }

  private int hash(K key) {
    if (key == null) return 0;
    return Math.abs(key.hashCode()) % cap;
  }
}
