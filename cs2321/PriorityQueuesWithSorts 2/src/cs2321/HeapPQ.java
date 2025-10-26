package cs2321;

import java.util.Comparator;

import net.datastructures.*;

/**
 * A PriorityQueue based on an Unordered Sequence.
 * 
 * Course: CS2321 Section ALL Assignment: #3
 * 
 * @author Alex Stanage
 */

public class HeapPQ<K extends Comparable<K>, V> implements AdaptablePriorityQueue<K, V> {

	DefaultComparator<K> self;
	int size;
	ArrayList<Entry<K, V>> list;

	public HeapPQ() {
		self = new DefaultComparator<K>();
		size = 0;
		list = new ArrayList<Entry<K, V>>();
	}

	public HeapPQ(Comparator<K> c) {
		size = 0;
		self = new DefaultComparator<K>();
		list = new ArrayList<Entry<K, V>>();
	}

	/**
	 * The entry should be bubbled up to its appropriate position
	 * 
	 * @param int
	 *            move the entry at index j higher if necessary, to restore the
	 *            heap property
	 */
	
	@TimeComplexity("O(n)")
	public void upheap(int j) {
		while (self.compare(list.get(j).getKey(), list.get((j - 1) / 2).getKey()) < 0) {
			Entry<K, V> temp = list.get(j);
			Entry<K, V> temp2 = list.get((j - 1) / 2);

			list.set(j, temp2);
			list.set(((j - 1) / 2), temp);

			j = (j - 1) / 2;
		}
	}

	/**
	 * The entry should be bubbled down to its appropriate position
	 * 
	 * @param int
	 *            move the entry at index j lower if necessary, to restore the
	 *            heap property
	 */
	@TimeComplexity("O(n)")
	public void downheap(int j) {
		while (self.compare(list.get(j).getKey(), list.get((j * 2) + 1).getKey()) > 0) {
			Entry<K, V> temp = list.get(j);
			Entry<K, V> temp2 = list.get((j * 2) + 1);

			list.set(j, temp2);
			list.set(((j * 2) + 1), temp);

			j = (j * 2) + 1;
		}
	}

	@TimeComplexity("O(1)")
	@Override
	public int size() {
		return size;
	}

	@TimeComplexity("O(1)")
	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	@TimeComplexity("O(n)")
	@Override
	public Entry<K, V> insert(K key, V value) throws IllegalArgumentException {
		Entry<K, V> newest = new PQEntry<>(key, value);

		list.add(size(), newest);
		
		size++;
		return newest;
	}

	@TimeComplexity("O(1)")
	@Override
	public Entry<K, V> min() {
		if (list.get(0) == null) {
			return null;
		}
		return list.get(0);
	}

	@TimeComplexity("O(1)")
	@Override
	public Entry<K, V> removeMin() {
		Entry<K, V> min = list.get(0);
		list.remove(0);
		size--;
		return min;
	}

	@TimeComplexity("O(n)")	
	@Override
	public void remove(Entry<K, V> entry) throws IllegalArgumentException {

		for(int i = 0; i < list.size(); i++){
			if(list.get(i) == entry){
				list.remove(i);
			}
		}
		size--;
	}

	@TimeComplexity("O(1)")
	@Override
	public void replaceKey(Entry<K, V> entry, K key) throws IllegalArgumentException {
		PQEntry<K, V> temp = (PQEntry<K, V>) entry;
		temp.setKey(key);
		entry = temp;
	}

	@TimeComplexity("O(1)")
	@Override
	public void replaceValue(Entry<K, V> entry, V value) throws IllegalArgumentException {
		PQEntry<K, V> temp = (PQEntry<K, V>) entry;
		temp.setValue(value);
		entry = temp;
	}

	public String toString() {

		int temp = 0;
		String output = "[ ";

		for (int i = 0; i < size; i++) {
			output += "(" + list.get(temp).getKey() + ", " + list.get(temp).getValue() + "), ";
			temp += 1;
		}
		output += "]";
		return output;

	}
	
	public String validate(){
		
		for(int i = 0; i < list.size();i++){
			if((self.compare(list.get(i).getKey(), list.get((i + 1) / 2).getKey()) < 0) && 
					(self.compare(list.get(i).getKey(), list.get((i + 2) / 2).getKey()) < 0)){
				return "Heap";
			}
		}
		return "Not a Heap";
	}

	public static void main(String... args) {
		HeapPQ<Double, Integer> test = new HeapPQ<Double, Integer>();
		
		test.insert(1.0, 1);
		test.insert(2.0, 1);
		test.insert(4.0, 1);
		test.insert(5.0, 1);
		test.insert(1.0, 1);
		test.insert(1.0, 1);

		test.replaceValue(test.min(), 5);
		test.replaceKey(test.min(), 3.0);
		
		System.out.println(test.min().getKey());
		test.remove(test.min());
		test.upheap(4);
		System.out.println(test.toString());
		
		System.out.println(test.validate());

	}

}
