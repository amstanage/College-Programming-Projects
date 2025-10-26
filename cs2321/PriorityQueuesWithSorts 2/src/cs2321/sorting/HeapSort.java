package cs2321.sorting;

import cs2321.HeapPQ;
import cs2321.TimeComplexity;

public class HeapSort<K extends Comparable<K>> extends PQSort<K> implements Sorter<K> {
	/**
	 * sort - Perform an PQ sort using a Heap
	 * 
	 * @param array
	 *            - Array to sort
	 */
	
	@TimeComplexity("O(nlogn)")
	public void sort(K[] array) {
		super.sort(array, new HeapPQ<K, K>());
	}

	public static void main(String... args) {
		HeapSort self = new HeapSort();

		// Create the test array :
		Integer[] arr = new Integer[100000];

		java.util.Random random = new java.util.Random();

		for (int i = 0; i < 100000; i++) {
			arr[i] = random.nextInt(100000);
		}

		double start = System.nanoTime();

		self.sort(arr);
		double stop = System.nanoTime();

		double average = (stop - start) / 1000000;

		System.out.println(average);
	}
}
