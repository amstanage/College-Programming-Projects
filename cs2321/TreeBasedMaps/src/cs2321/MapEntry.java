package cs2321;
import net.datastructures.Entry;
import java.util.Map;

public class MapEntry<K, V> implements Entry<K, V> {
		private K k;
		private V v;
		
		public MapEntry(K key, V value){
			k = key;
			v = value;
		}
		
		
		public K getKey() {
			return k;
		}

		
		public V getValue() {
			return v;
		}
		
		protected void setKey(K key){
			k = key;
		}

		
		public V setValue(V value) {
			V old = v;
			v = value;
			return old;
		}
		


	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	}

	