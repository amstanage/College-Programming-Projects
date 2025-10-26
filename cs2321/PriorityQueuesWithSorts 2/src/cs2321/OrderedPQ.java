package cs2321;

import java.util.Comparator;

import cs2321.DoublyLinkedList.DoublyLinkedListIterator;
import net.datastructures.*;

/**
 * A PriorityQueue based on an Unordered Doubly Linked List.
 * 
 * Course: CS2321 Section ALL Assignment: #3
 * 
 * @author Alex Stanage
 */

public class OrderedPQ<K extends Comparable<K>, V> implements PriorityQueue<K, V> {
	int size;
	DoublyLinkedList<PQEntry<K, V>> list;
	DefaultComparator<K> self;

	public OrderedPQ() {
		size = 0;
		list = new DoublyLinkedList<PQEntry<K, V>>();
		self = new DefaultComparator<K>();
	}

	public OrderedPQ(Comparator<K> c) {
		self = new DefaultComparator<K>();
		size = 0;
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

	@SuppressWarnings("unchecked")
	@TimeComplexity("O(n)")
	@Override
	public Entry<K, V> insert(K key, V value) throws IllegalArgumentException {
		Entry<K, V> newest = new PQEntry<>(key, value);
		Position<PQEntry<K, V>> search = list.last();

		if (size == 0) {
			list.addFirst((PQEntry<K, V>) newest);
		} else {
			while (list.before(search) != null && self.compare(newest.getKey(), search.getElement().getKey()) < 0) {
				search = list.before(search);
			}
			if (search == null) {
				System.out.println("NULL " + size);
			}
			list.addAfter((Position<PQEntry<K, V>>) search, (PQEntry<K, V>) newest);
		}
		size++;
		return newest;
	}

	@TimeComplexity("O(1)")
	@Override
	public Entry<K, V> min() {
		if (isEmpty()) {
			return null;
		}
		return (Entry<K, V>) list.first().getElement();
	}

	@TimeComplexity("O(1)")
	@Override
	public Entry<K, V> removeMin() {
		Entry< K, V > min = min();
		list.remove(list.first());
		size--;
		return min;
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
		OrderedPQ<Double, Integer> test = new OrderedPQ<Double, Integer>();

		test.insert(0.0, 2);
		test.insert(1.0, 4);
		test.insert(4.0, 4);
		test.insert(3.0, 4);

		System.out.println(test.min().getValue());

		test.removeMin();

		System.out.println(test.min().getKey());
		System.out.println(test.toString());
		System.out.println(test.size());
	}

}
