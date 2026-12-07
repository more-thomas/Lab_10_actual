import java.util.Objects;
import java.util.HashMap;
import java.util.Map;

public class HashTable<K, V> implements MyMap<K, V> {
  private HashNode<K, V>[] table;
  private int size;

  public HashTable(HashNode<K, V>[] table, int size) {
    this.table = table;
    this.size = size;
  }

  //makes an empty hash table
  public static <K, V> HashTable<K, V> emptyTable() {
    HashNode<K, V>[] buckets = new HashNode[10];
    return new HashTable<>(buckets, 0);
  }

  // Finds the value at a given key, returns error if no value @ key
  @Override
  public V getItem(K key) {
    int index = Math.floorMod(key.hashCode(), table.length);
    HashNode<K, V> current = table[index];

    while (current != null) {
      if (current.key().equals(key)) {
        return current.value();
      }
      current = current.rest();
    }

    throw new IllegalArgumentException("Key not found: " + key);
  }

  // Takes key & value and inserts into table w/ key % size
  @Override
  public void setItem(K key, V value) {
    int index = Math.floorMod(key.hashCode(), table.length);
    HashNode<K, V> current = table[index];

    while (current != null) {
      if (current.key().equals(key)) {
        table[index] = replaceValue(table[index], key, value);
        return;
      }
      current = current.rest();
    }

    if (size == table.length) {
      resize();
      index = Math.floorMod(key.hashCode(), table.length);
    }

    table[index] = new HashNode<>(key, value, table[index]);
    size++;
  }

  // Rebuilds the chain up to the matching key and replaces its value
  public HashNode<K, V> replaceValue(HashNode<K, V> node, K key, V value) {
    if (node.key().equals(key)) {
      return new HashNode<>(node.key(), value, node.rest());
    }

    return new HashNode<>(
            node.key(), node.value(), replaceValue(node.rest(), key, value)
    );
  }


  // Doubles the table's capacity and moves each entry to its new bucket
  public void resize() {
    HashNode<K, V>[] oldTable = table;
    table = new HashNode[oldTable.length * 2];

    for (HashNode<K, V> bucket : oldTable) {
      HashNode<K, V> current = bucket;

      while (current != null) {
        int index = Math.floorMod(current.key().hashCode(), table.length);
        table[index] = new HashNode<>(
                current.key(), current.value(), table[index]
        );
        current = current.rest();
      }
    }
  }

  //Uses a given key to remove a key-value pair from the table & returns the removed value
  @Override
  public V removeItem(K key) {
    V value = getItem(key);
    int index = Math.floorMod(key.hashCode(), table.length);

    table[index] = removeFromChain(table[index], key);
    size--;

    return value;
  }

  // Rebuilds the chain, skipping the node with the matching key
  private HashNode<K, V> removeFromChain(HashNode<K, V> node, K key) {
    if (node.key().equals(key)) {
      return node.rest();
    }

    return new HashNode<>(node.key(), node.value(), removeFromChain(node.rest(), key));
  }

  // Returns true if the table contains the key
  @Override
  public boolean contains(K key) {
    int index = Math.floorMod(key.hashCode(), table.length);
    HashNode<K, V> current = table[index];

    while (current != null) {
      if (current.key().equals(key)) {
        return true;
      }
      current = current.rest();
    }

    return false;
  }

  // Returns the number of key-value pairs in the table
  @Override
  public int size() {
    return size;
  }

  // Returns all key-value pairs in a single linked list
  @Override
  public HashNode<K, V> entries() {
    HashNode<K, V> result = null;

    for (HashNode<K, V> bucket : table) {
      HashNode<K, V> current = bucket;

      while (current != null) {
        result = new HashNode<>(current.key(), current.value(), result);
        current = current.rest();
      }
    }

    return result;
  }

  // hash table equals method
  @Override
  public boolean equals(Object obj){
    if(obj instanceof HashTable){
      HashTable other = (HashTable)obj;

      return Objects.equals(obj, other);
    } else {
      return false;
    }
  }










}
