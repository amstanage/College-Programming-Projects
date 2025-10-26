package cs2321;
/**
 * @author Alex Stanage
 * cs2321 prog5
 */
import java.util.Comparator;
import java.util.Iterator;

import net.datastructures.Entry;
import net.datastructures.Map;

@SpaceComplexity("O(n)")
public class UnorderedMap<K,V> implements Map<K,V>{
	Comparator<K> com;
	private ArrayList<MapEntry<K,V>> hashSet = new ArrayList<MapEntry<K,V>>();

	public UnorderedMap() {	
		com = new DefaultComparator<>();
	}

	/* 
	 * @param comparator - on construction, set comparator
	 */
	public UnorderedMap(Comparator<K> comparator) {
		com = comparator;
	}

	/*
	 * @param comparator - the comparator to set
	 */
	public void setComparator(Comparator<K> comparator) {
		// TODO Add necessary initialization
	}

	@TimeComplexity("O(1)")
	private int index(K key){
		int size = hashSet.size();
		for(int i = 0; i < size; i += 1){
			if(hashSet.get(i).getKey().equals(key)){
				return i;
			}
		}
		return -1;
	}

	/*
	 * This method returns the size of the map
	 */

	@Override
	@TimeComplexity("O(1)")
	public int size() {
		return hashSet.size();
	}

	/*
	 * Returns true if the map is empty, otherwise returns false
	 */

	@Override
	@TimeComplexity("O(1)")
	public boolean isEmpty() {
		if(hashSet.size() <= 0){
			return true;
		}
		else{
			return false;
		}
	}

	/*
	 * get returns the value that is associated with the given key
	 * 
	 * @param key - key which we are looking for its value
	 */
	@Override
	@TimeComplexity("O(n)")
	public V get(K key) {
		int i = index(key);
		if(i == -1) {
			return null;
		}
		return hashSet.get(i).getValue();
	}

	/*
	 * Puts a key value pair into the map
	 *
	 * @param key - key in map
	 * @param value - value for key in map
	 */
	@Override
	@TimeComplexity("O(1)")
	public V put(K key, V value) {
		int i = index(key);
		if(i == -1) {
			hashSet.add(hashSet.size(),new MapEntry<>(key,value));
			return null;
		}
		else {
			return hashSet.get(i).setValue(value);
		}
	}

	/*
	 * Produce a hashValue for a given key
	 */
	@TimeComplexity("O(1)")
	private int hashValue(K key) {
		return (int)((Math.abs(key.hashCode())) % hashSet.size());
	}

	/*
	 * Putanother is used to put values for duplicate keys in hashMultiMap
	 *
	 * @param key - key for map
	 * @param value - value for key in map
	 */
	@TimeComplexity("O(1)")
	public void putAnother(K key, V value){
		hashSet.add(hashValue(key), new MapEntry<K,V>(key,value));
	}

	/*
	 * GetAnother is used to get values for duplicate keys in hashMultiMap
	 *
	 * @param key - key for map
	 */
	@TimeComplexity("O(n)")
	int pos = 0;
	public Iterator<MapEntry<K, V>> getAnother(K key) {
		ArrayList<MapEntry<K,V>> list = new ArrayList<MapEntry<K,V>>();
		for(MapEntry<K,V> keyPos : hashSet){
			if(com.compare(keyPos.getKey(), key) == 0){
				list.add(pos, keyPos);
				pos += 1;
			}
		}
		return list.iterator();
	}

	/*
	 * Removes the key value pair for given key
	 *
	 * @param key - key to be removed
	 */
	@Override
	@TimeComplexity("O(n)")
	public V remove(K key) {
		int i = index(key);
		int size = size();
		if(i == -1){
			return null;
		}
		V answer = hashSet.get(i).getValue();
		if(i != size - 1){
			hashSet.set(i, hashSet.get(size - 1));
		}
		hashSet.remove(size - 1);
		return answer;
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
					Iterator<MapEntry<K, V>> iterator = hashSet.iterator();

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
						// TODO Auto-generated method stub
						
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
					Iterator<MapEntry<K, V>> iterator = hashSet.iterator();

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
						// TODO Auto-generated method stub
						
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
		return new Iterable<Entry<K, V>>() {
			private ArrayList<MapEntry<K, V>> list;
			private int index;
			@Override
			public Iterator<Entry<K, V>> iterator() {
				this.list = hashSet;
				//ArrayList<MapEntry<K,V>> iteratorhashSet = new ArrayList<MapEntry<K,V>>();
				index = 0;;

				return new Iterator<Entry<K, V>>() {
					Iterator<MapEntry<K, V>> iterator = hashSet.iterator();

					@Override
					public boolean hasNext() {
						return iterator.hasNext();
					}

					@Override
					public Entry<K, V> next() {
						return iterator.next();
					}

					public void remove(){
						hashSet.remove(--index);
					}
				};
			}
		};
	}
}
