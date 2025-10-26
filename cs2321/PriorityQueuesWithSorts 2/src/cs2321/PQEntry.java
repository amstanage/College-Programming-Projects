package cs2321;

import net.datastructures.Entry;
import net.datastructures.Position;

public class PQEntry<K, V> implements Entry<K, V>, Position<Entry<K,V>> {

	K k;
	V v;

	public PQEntry(K key, V val) {
		k = key;
		v = val;
	}

	@Override
	public K getKey() {

		return k;
	}

	@Override
	public V getValue() {

		return v;
	}

	public void setKey(K key) {
		k = key;
	}

	public void setValue(V value) {
		v = value;
	}

	@Override
	public Entry<K, V> getElement() throws IllegalStateException {
		
		Entry<K,V> newEntry = new PQEntry<K ,V>(getKey(), getValue());
		
		return newEntry;
	}
	
	public static void main(String...args){
		
	}
}
