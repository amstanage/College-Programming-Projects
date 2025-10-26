package cs2321;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Random;

import net.datastructures.*;

public class HashMap<K, V> implements Map<K, V> {

	private UnorderedMap table;
	protected int n = 0;
	protected int capacity;
	private int prime = 17;
	private long scale, shift;

	/**
	 * Constructor that takes a hash size
	 * 
	 * @param hashsize
	 *            The number of buckets to initialize in the HashMap
	 * @param comparator
	 *            - on construction, set comparator
	 */
	public HashMap(int hashsize, Comparator<K> comparator) {
		comparator = new DefaultComparator<K>();
		capacity = hashsize;
		Random rand = new Random();
		scale = rand.nextInt(prime - 1) + 1;
		shift = rand.nextInt(prime);
		createTable();
	}

	protected void createTable() {
		table = new UnorderedMap();
	}

	/**
	 * Constructor that takes a hash size
	 * 
	 * @param hashsize
	 *            The number of buckets to initialize in the HashMap
	 */
	public HashMap(int hashsize) {
		this(hashsize, new DefaultComparator<K>());
	}

	/*
	 * @param comparator - the comparator to set
	 */
	public void setComparator(Comparator<K> comparator) {
		comparator = new DefaultComparator<K>();
	}

	public HashMap() {
		this(17);
	}

	@TimeComplexity("O(1)")
	@Override
	public int size() {
		return n;
	}

	@TimeComplexity("O(1)")
	@Override
	public boolean isEmpty() {
		return n == 0;
	}
	
	private int hashValue(K key){
		return (int) ((Math.abs(key.hashCode() * scale + shift) % prime) % capacity);
	}

	@TimeComplexity("O(logn)")
	protected V bucketGet(int h, K k) {
		UnorderedMap<K, V> bucket = table;
		if (bucket == null)
			return null;
		return bucket.get(k);
	}

	@TimeComplexity("O(1)")
	@Override
	public V get(K key) {
		return bucketGet(hashValue(key), key);
	}

	protected V bucketPut(K k, V v) {
		UnorderedMap<K, V> bucket = table;
		if (bucket == null) {
			bucket = table = new UnorderedMap();
		}
		int oldSize = bucket.size();
		V answer = bucketPut(k, v);
		n -= (oldSize - bucket.size());
		return answer;
	}

	@TimeComplexity("O(1)")
	@Override
	public V put(K key, V value) {
		V answer = bucketPut(key, value);
		if (n > capacity / 2) {
			resize(2 * capacity - 1);
		}
		n++;
		return answer;
	}

	@TimeComplexity("O(1)")
	private void resize(int newCap) {
		ArrayList<Entry<K, V>> buffer = new ArrayList<>();
		for (Entry<K, V> e : entrySet()) {
			buffer.add(n, e);
		}
		capacity = newCap;
		createTable();
		n = 0;
		for (Entry<K, V> e : buffer) {
			put(e.getKey(), e.getValue());
		}
	}

	@TimeComplexity("O(1)")
	protected V bucketRemove(int h, K k) {
		UnorderedMap<K, V> bucket = table;
		if (bucket == null)
			return null;
		int oldSize = bucket.size();
		V answer = bucket.remove(k);
		n -= (oldSize - bucket.size());
		return answer;
	}

	@TimeComplexity("O(1)")
	@Override
	public V remove(K key) {
		n--;
		return bucketRemove(hashValue(key), key);
	}

	private class KeyIterator implements Iterator<K> {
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

	private class KeyIterable implements Iterable<K> {
		public Iterator<K> iterator() {
			return new KeyIterator();
		}
	}

	@TimeComplexity("O(n)")
	@Override
	public Iterable<K> keySet() {
		return new KeyIterable();
	}

	private class ValueIterator implements Iterator<V> {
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

	private class ValueIterable implements Iterable<V> {
		public Iterator<V> iterator() {
			return new ValueIterator();
		}
	}

	@Override
	public Iterable<V> values() {
		return new ValueIterable();
	}

	private class EntryIterator implements Iterator<Entry<K, V>> {
		private int j = 0;

		@Override
		public boolean hasNext() {
			return j < table.size();
		}

		@TimeComplexity("O(logn)")
		@Override
		public Entry<K, V> next() {
			if (j == table.size()) {
				return null;
			}
			return (Entry<K, V>) table.get(j++);
		}

		public void remove() {
			throw new UnsupportedOperationException();
		}
	}

	private class EntryIterable implements Iterable<Entry<K, V>> {
		@Override
		public Iterator<Entry<K, V>> iterator() {
			return (Iterator<Entry<K, V>>) new EntryIterable();
		}

	}

	@Override
	public Iterable<Entry<K, V>> entrySet() {
		return new EntryIterable();
	}
	
	public static void main(String...args){
		
	}

}
