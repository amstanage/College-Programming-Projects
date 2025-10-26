package cs2321;

import java.util.Comparator;
import java.util.Iterator;

import net.datastructures.Entry;
import net.datastructures.Map;

public class UnorderedMap<K, V> implements Map<K, V> {

	ArrayList<MapEntry<K, V>> list;
	DefaultComparator<K> self;
	int size;

	public UnorderedMap() {
		size = 0;
		self = new DefaultComparator();
		list = new ArrayList<MapEntry<K, V>>();
	}

	/*
	 * @param comparator - on construction, set comparator
	 */
	public UnorderedMap(Comparator<K> comparator) {
		size = 0;
		self = new DefaultComparator();
		list = new ArrayList<MapEntry<K, V>>();
	}

	/*
	 * @param comparator - the comparator to set
	 */
	public void setComparator(Comparator<K> comparator) {
		comparator = new DefaultComparator();

	}

	@TimeComplexity("O(1)")
	@Override
	public int size() {
		return list.size();
	}

	@TimeComplexity("O(1)")
	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	@TimeComplexity("O(n)")
	private int findIndex(K key) {
		int n = list.size();
		for (int i = 0; i < n; i++) {
			if (((Entry<K, V>) list.get(i)).getKey().equals(key)) {
				return i;
			}
		}
		return -1;
	}

	@TimeComplexity("O(logn)")
	@Override
	public V get(K key) {
		int j = findIndex(key);
		if (j == -1) {
			return null;
		}
		return ((Entry<K, V>) list.get(j)).getValue();
	}

	@TimeComplexity("O(logn)")
	@Override
	public V put(K key, V value) {
		int j = findIndex(key);
		if (j == -1) {
			list.add(j, new MapEntry<K, V>(key, value));
			size++;
			return null;
		} else {
			return list.get(j).setValue(value);
		}
	}

	@TimeComplexity("O(n)")
	@Override
	public V remove(K key) {
		int j = findIndex(key);
		int n = size();
		if (j == -1) {
			return null;
		}
		V place = list.get(j).getValue();
		if (j != n - 1) {
			list.set(j, list.get(n - 1));
		}
		list.remove(n - 1);
		size--;
		return place;
	}

	public class KeyIterator implements Iterator<K> {
		private Iterator<Entry<K, V>> entries = entrySet().iterator();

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

	@Override
	public Iterable<K> keySet() {
		return new KeyIterable();
	}

	public class ValueIterator implements Iterator<V> {
		private Iterator<Entry<K, V>> entries = entrySet().iterator();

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

	@TimeComplexity("O(n)")
	@Override
	public Iterable<V> values() {
		return new ValueIterable();
	}

	private class EntryIterator implements Iterator<Entry<K, V>> {
		private int j = 0;

		@Override
		public boolean hasNext() {
			return j < list.size();
		}

		@Override
		public Entry<K, V> next() {
			if (j == list.size()) {
				return null;
			}
			return list.get(j++);
		}

		public void remove() {
			throw new UnsupportedOperationException();
		}
	}

	public class EntryIterable implements Iterable<Entry<K, V>> {
		@Override
		public Iterator<Entry<K, V>> iterator() {
			return (Iterator<Entry<K, V>>) new EntryIterable();
		}

	}

	@TimeComplexity("O(logn)")
	@Override
	public Iterable<Entry<K, V>> entrySet() {
		return new EntryIterable();
	}

	public static void main(String... args) {

	}
}
