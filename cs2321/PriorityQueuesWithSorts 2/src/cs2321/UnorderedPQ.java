package cs2321;

import java.util.Comparator;

import cs2321.DoublyLinkedList.DoublyLinkedListIterator;
import cs2321.DoublyLinkedList.Node;
import net.datastructures.*;

/**
 * A PriorityQueue based on an Unordered Doubly Linked List.
 * 
 * Course: CS2321 Section ALL Assignment: #3
 * 
 * @author Alex Stanage
 */

public class UnorderedPQ<K extends Comparable<K>, V> implements PriorityQueue<K, V> {

	int size;
	DoublyLinkedList<PQEntry<K, V>> list;
	DefaultComparator<K> self;

	public UnorderedPQ() {
		size = 0;
		list = new DoublyLinkedList<PQEntry<K, V>>();
	}

	public UnorderedPQ(Comparator<K> c) {
		self = new DefaultComparator<K>();
		size = 0;
		list = new DoublyLinkedList<PQEntry<K, V>>();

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

	@TimeComplexity("O(1)")
	@Override
	public Entry<K, V> insert(K key, V value) throws IllegalArgumentException {
		PQEntry<K, V> entry = new PQEntry<K, V>(key, value);

		list.addFirst(entry);
		size++;
		return entry;
	}

	@TimeComplexity("O(n)")
	@Override
	public Entry<K, V> min() {
		if (isEmpty()) {
			return null;
		}
		DoublyLinkedListIterator iter = (DoublyLinkedListIterator) list.iterator();
		PQEntry<K, V> min = list.first().getElement();

		while (iter.hasNext()) {
			PQEntry<K, V> val = (PQEntry<K, V>) iter.next();

			if (self.compare((val.getElement().getKey()), min.getKey()) == -1) {
				min = (PQEntry<K, V>) val.getElement();
			}
		}
		return min;
	}

	@TimeComplexity("O(1)")
	@Override
	public Entry<K, V> removeMin() {
		if (size() == 0 || isEmpty()) {
			return null;
		}
		Entry<K, V> min = min();
		list.removeN((Position<PQEntry<K, V>>) (min));

		size--;

		return (Entry<K, V>) min;
	}

	@TimeComplexity("O(n)")
	public String toString() {

		Position<PQEntry<K, V>> temp = list.first();
		String output = "[ ";

		for (int i = 0; i < size; i++) {
			output += "(" + temp.getElement().getKey() + ", " + temp.getElement().getValue() + "), ";
			temp = list.after(temp);
		}
		output += "]";
		return output;

	}

	public static void main(String... args) {

		UnorderedPQ<Double, String> test = new UnorderedPQ<Double, String>(new DefaultComparator<Double>());

		System.out.println(test.size());

		test.insert(2.0, "A");
		test.insert(1.0, "B");
		test.insert(3.0, "C");
		test.insert(0.0, "D");
		
		System.out.println(test.removeMin().getKey());
		System.out.println(test.toString());

		System.out.println(test.size());
		System.out.println(test.min().getValue());
	}

}
