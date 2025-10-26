package cs2321;

import java.util.Iterator;

import net.datastructures.Entry;
import net.datastructures.List;
import net.datastructures.Map;

public class HashMultiMap<K, V> {

	Map<K, List<V>> map = new HashMap<>();
	int size = 0;
	@TimeComplexity("O(1)")
	public int size() {
		return size;
	}
	@TimeComplexity("O(1)")
	public boolean isEmpty() {
		return size == 0;
	}

	/*
	 * Returns a collection of all values associated with key k in the map.
	 * Don't return null, but return a collection that hold no data.
	 */
	@TimeComplexity("O(logn)")
	public Iterable<V> get(K key) {
		List<V> secondary = map.get(key);
		if(secondary != null){
			return secondary;
		}
		return new ArrayList<>();
	}

	/*
	 * Adds a new entry to the multimap associating key k with value v, without
	 * overwriting any existing mappings for key k.
	 */
	@TimeComplexity("O(logn)")
	public void put(K key, V value) {
		List<V> secondary = map.get(key);
		if(secondary == null){
			secondary = new ArrayList<>();
			map.put(key, secondary);
		}
		secondary.add(size(), value);
		size++;
	}

	/*
	 * Removes an entry mapping key k to value v from the multimap.
	 */
	@TimeComplexity("O(n)")
	public boolean remove(K key, V value) {
		boolean wasRemoved = false;
		List<V> secondary = map.get(key);
		if(secondary != null){
			wasRemoved = (boolean) secondary.remove((int) value);
			if(wasRemoved){
				size--;
				if(secondary.isEmpty()){
					map.remove(key);
				}
			}
		}
		return wasRemoved;
	}

	/*
	 * Removes all entries having key equal to k from the multimap.
	 */
	@TimeComplexity("O(n)")
	public Iterable<V> removeAll(K key) {
		List <V> secondary = map.get(key);
		if(secondary != null){
			size -= secondary.size();
			map.remove(key);
		} else {
			secondary = new ArrayList<>();
		}
		return secondary;
	}

	public class KeyIterator implements Iterator<K> {
		private Iterator<Entry<K, V>> entries = (Iterator<Entry<K, V>>) keySet().iterator();

		public boolean hasNext() {
			return entries.hasNext();
		}

		public K next() {
			return entries.next().getKey();
		}

		public void remove() {
			throw new UnsupportedOperationException();
		}
	}

	public class KeyIterable implements Iterable<K> {
		public Iterator<K> iterator() {
			return new KeyIterator();
		}
	}

	public Iterable<K> keySet() {
		return new KeyIterable();
	}

	public class ValueIterator implements Iterator<V> {
		private Iterator<Entry<K, V>> entries = (Iterator<Entry<K, V>>) keySet().iterator();

		public boolean hasNext() {
			return entries.hasNext();
		}

		public V next() {
			return entries.next().getValue();
		}

		public void remove() {
			throw new UnsupportedOperationException();
		}
	}

	public class ValueIterable implements Iterable<V> {
		public Iterator<V> iterator() {
			return new ValueIterator();
		}
	}

	public Iterable<V> values() {
		return new ValueIterable();
	}

	public static void main(String... args) {

	}
}
