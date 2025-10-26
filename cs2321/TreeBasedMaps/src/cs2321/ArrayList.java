package cs2321;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Iterator;

//import cs2321.DoublyLinkedList.Node;
import net.datastructures.List;

/**
 * @author Alex Stanage CS2321 Spring 2016 Assignment 1
 * @param<E>
 */

public class ArrayList<E> implements List<E> {
	int size = 0;
	E[] array;

	@TimeComplexity("O(1)")
	public ArrayList() {
		array = (E[]) (new Object[2]);
	}

	/**
	 * Returns the number of elements in the list
	 */
	@TimeComplexity("O(1)")
	@Override
	public int size() {
		return size; // returns list size
	}

	/**
	 * returns true if the list is empty, false if otherwise
	 */
	@TimeComplexity("O(1)")
	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	@TimeComplexity("O(1)")
	@Override
	public E get(int i) throws IndexOutOfBoundsException {
		if (i > size || i < 0) {
			throw new IndexOutOfBoundsException("Index out of bounds: " + i + ", size is: " + size);
		}
		return array[i];
	}

	@TimeComplexity("O(1)")
	@Override
	public E set(int i, E e) throws IndexOutOfBoundsException {
		if (i > size) {
			throw new IndexOutOfBoundsException("Index is greater than size, size = " + size + " index is: " + i);
		}
		E j = array[i];

		array[i] = e;

		return j;
	}

	@TimeComplexity("O(n)")
	@Override
	public void add(int i, E e) throws IndexOutOfBoundsException {
		if (i < 0 || i > size) {
			throw new IndexOutOfBoundsException("Index out of bounds: " + i + " size is: " + size);
		}
		if (size >= array.length) {
			array = copy(array);
		}
		for (int j = size - 1; j >= i; j--) {
			array[j + 1] = array[j];
		}
		array[i] = e;
		size++;
	}

	@TimeComplexity("O(n)")
	@Override
	public E remove(int i) throws IndexOutOfBoundsException {
		if (i < size) {
			E obj = array[i];
			array[i] = null;
			int tmp = i;
			while (tmp < size - 1) {
				array[tmp] = array[tmp + 1];
				array[tmp + 1] = null;
				tmp++;
			}
			size--;
			return obj;
		} else {
			throw new IndexOutOfBoundsException();
		}
	}

	@Override
	public Iterator<E> iterator() {

		return new ArrayListIterator();
	}

	@TimeComplexity("O(n)")
	private E[] copy(E[] a) {
		E[] arr = (E[]) (new Object[size + 2]);
		for (int i = 0; i < size; i++) {
			arr[i] = a[i];
		}
		return arr;
	}

	@TimeComplexity("O(1)")
	private class ArrayListIterator implements Iterator<E> {

		int index = 0;

		private ArrayListIterator() {

		}

		public boolean hasNext() {
			if (index < size) {
				return true;
			}
			return false;
		}

		public E next() {
			E temp = array[index];
			index++;
			return temp;

		}
	}

	public static void main(String... args) throws FileNotFoundException {

		ArrayList<ArrayList<Integer>> a = new ArrayList<ArrayList<Integer>>();

		for (int i = 0; i < 5000; i++) {
			a.add(i, new ArrayList<Integer>());
			for (int j = 0; j < 100; j++) {
				a.get(i).add(j, j);
			}
		}
		//
		PrintWriter test1 = new PrintWriter(new File("test1.txt"));
		long start = 0;
		long stop = 0;

		for (int i = 0; i < 100; i++) {
			start = System.nanoTime();
			for (int j = 0; j < 5000; j++) {
				a.get(i).get(i);
			}
			stop = System.nanoTime();
			// System.out.println(i + " " + (stop - start) / 5000);
			test1.println(i + " " + (stop - start) / 5000);
		}
		start = 0;
		stop = 0;
		test1.close();
		//
		// //
		// ------------------------------------------------------------------------------

		PrintWriter test2 = new PrintWriter(new File("test2.txt"));

		for (int i = 0; i < 200; i++) {
			ArrayList<ArrayList<Integer>> b = new ArrayList<ArrayList<Integer>>();

			for (int k = 0; k < 5000; k++) {
				b.add(k, new ArrayList<Integer>());
			}
			start = System.nanoTime();
			for (int j = 0; j < 5000; j++) {
				for (int k = 0; k < i; k++) {
					b.get(j).add(0, 0);
				}
			}
			stop = System.nanoTime();
			long total = (stop - start) / 5000;
			test2.println(i + " " + total);
		}
		test2.close();

		// --------------------------------------------------------------------------------

		PrintWriter test3 = new PrintWriter(new File("test3.txt"));

		for (int i = 0; i < 200; i++) {
			ArrayList<ArrayList<Integer>> c = new ArrayList<ArrayList<Integer>>();

			for (int k = 0; k < 5000; k++) {
				c.add(k, new ArrayList<Integer>());
			}
			start = System.nanoTime();
			for (int j = 0; j < 5000; j++) {
				for (int k = 0; k < i; k++) {
					c.get(j).add(c.get(j).size(), 0);
				}
			}
			stop = System.nanoTime();
			long total = (stop - start) / 5000;
			test3.println(i + " " + total);
		}
		test3.close();

	}
}
