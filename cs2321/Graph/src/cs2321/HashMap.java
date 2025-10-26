package cs2321;

/**
 * @author Alex Stanage
 */
import java.util.Comparator;
import java.util.Iterator;
import net.datastructures.*;

@SpaceComplexity("O(n)")
public class HashMap<K, V> implements Map<K, V> {

	Comparator<K> com;// creating default comparator
	private UnorderedMap<K, V>[] hashTable;
	int numOfEntries = 0;
	int capacity = 2;

	/**
	 * Constructor that takes a hash size
	 * 
	 * @param hashsize
	 *            The number of buckets to initialize in the HashMap
	 * @param comparator
	 *            - on construction, set comparator
	 */
	public HashMap(int hashsize, Comparator<K> comparator) {
		this.com = comparator;
		hashsize = numOfEntries;
	}

	/**
	 * Constructor that takes a hash size
	 * 
	 * @param hashsize
	 *            The number of buckets to initialize in the HashMap
	 */
	public HashMap(int hashsize) {
		com = new DefaultComparator<>();
	}

	/*
	 * @param comparator - the comparator to set
	 */
	public void setComparator(Comparator<K> comparator) {
		// TODO Add necessary initialization
	}

	@SuppressWarnings("unchecked")
	public HashMap() {
		hashTable = (UnorderedMap<K, V>[]) new UnorderedMap[capacity];
	}

	@SuppressWarnings("unchecked")
	public void createTable() {
		hashTable = (UnorderedMap<K, V>[]) new UnorderedMap[capacity];
	}

	/*
	 * This method returns the size of the map
	 */

	@Override
	@TimeComplexity("O(1)")
	public int size() {
		return numOfEntries;
	}

	/*
	 * Returns true if the map is empty, otherwise returns false
	 */

	@Override
	@TimeComplexity("O(1)")
	public boolean isEmpty() {
		if (size() <= 0) {
			return true;
		} else {
			return false;
		}
	}

	/*
	 * get returns the value that is associated with the given key
	 * 
	 * @param key - key which we are looking for its value
	 */

	@TimeComplexity("O(1)")
	protected V getHelper(int i, K k) {
		UnorderedMap<K, V> bucket = hashTable[i];
		if (bucket == null) {
			return null;
		}
		return bucket.get(k);
	}

	@Override
	@TimeComplexity("O(1)")
	public V get(K key) {
		return getHelper(hashValue(key), key);
	}

	/*
	 * Puts a key value pair into the map
	 *
	 * @param key - key in map
	 * 
	 * @param value - value for key in map
	 */
	@TimeComplexity("O(1)")
	protected V putHelper(int i, K k, V v) {
		UnorderedMap<K, V> bucket = hashTable[i];
		if (bucket == null) {
			bucket = hashTable[i] = new UnorderedMap<>();
		}
		int originalSize = bucket.size();
		V ans = bucket.put(k, v);
		numOfEntries += (bucket.size() - originalSize);
		return ans;
	}

	@Override
	@TimeComplexity("O(1)")
	public V put(K key, V value) {
		V ans = putHelper(hashValue(key), key, value);
		if (numOfEntries > capacity / 2) {
			resize(2 * capacity - 1);
		}
		return ans;
	}

	/*
	 * Removes the key value pair for given key
	 *
	 * @param key - key to be removed
	 */
	@TimeComplexity("O(1)")
	protected V removeHelper(int i, K k) {
		UnorderedMap<K, V> bucket = hashTable[i];
		if (bucket == null) {
			return null;
		}
		int originalSize = bucket.size();
		V ans = bucket.remove(k);
		numOfEntries += (bucket.size() - originalSize);
		return ans;
	}

	@Override
	@TimeComplexity("O(1)")
	public V remove(K key) {
		return removeHelper(hashValue(key), key);
	}

	/*
	 * Produce a hashValue for a given key
	 * 
	 * @param key key which hashValue will be produced from
	 */

	@TimeComplexity("O(1)")
	private int hashValue(K key) {
		return (int) ((Math.abs(key.hashCode())) % hashTable.length);
	}

	/*
	 * This method resizes the hashMap when the capacity is reached
	 * 
	 * @param nCap is the new capacity of the hashMap
	 */

	@TimeComplexity("O(1)")
	private void resize(int nCap) {
		ArrayList<Entry<K, V>> buff = new ArrayList<>();
		for (Entry<K, V> e : entrySet()) {
			buff.add(buff.size(), e);
		}
		capacity = nCap;
		createTable();
		numOfEntries = 0;
		for (Entry<K, V> e : buff) {
			put(e.getKey(), e.getValue());
		}
	}

	/*
	 * Returns an iterable set of all keys in the map
	 */
	@Override
	@TimeComplexity("O(n)")
	public Iterable<K> keySet() {
		return new Iterable<K>() {
			@Override
			public Iterator<K> iterator() {
				return new Iterator<K>() {
					Iterator<Entry<K, V>> iterator = entrySet().iterator();

					@Override
					public boolean hasNext() {
						return iterator.hasNext();
					}

					@Override
					public K next() {
						return iterator.next().getKey();
					}

					@Override
					public void remove() {
					}
				};
			}
		};
	}

	/*
	 * Returns an iterable set of all values in the map
	 */
	@Override
	@TimeComplexity("O(n)")
	public Iterable<V> values() {
		return new Iterable<V>() {
			@Override
			public Iterator<V> iterator() {
				return new Iterator<V>() {
					Iterator<Entry<K, V>> iterator = entrySet().iterator();

					@Override
					public boolean hasNext() {
						return iterator.hasNext();
					}

					@Override
					public V next() {
						return iterator.next().getValue();
					}

					@Override
					public void remove() {
					}
				};
			}
		};
	}

	/*
	 * Returns an iterable set of all entries in the map
	 */
	@Override
	@TimeComplexity("O(n)")
	public Iterable<Entry<K, V>> entrySet() {
		ArrayList<Entry<K, V>> buff = new ArrayList<>();
		for (int i = 0; i < capacity; i += 1) {
			if (hashTable[i] != null) {
				for (Entry<K, V> entry : hashTable[i].entrySet()) {
					buff.add(buff.size(), entry);
				}
			}
		}
		return buff;
	}
	
}
