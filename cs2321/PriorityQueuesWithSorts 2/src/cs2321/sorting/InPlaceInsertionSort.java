package cs2321.sorting;


import java.util.Arrays;

import cs2321.TimeComplexity;

public class InPlaceInsertionSort<K extends Comparable<K>> implements Sorter<K> {

	/**
	 * sort - Perform an in-place insertion sort
	 * 
	 * @param array
	 *            - Array to sort
	 */

	@TimeComplexity("O(n^2)")
	public void sort(K[] array) {
		for (int i = 0; i < array.length; i++) {
			K cur = array[i];
			int j = i - 1;
			while (j >= 0 && array[j].compareTo(cur) == 1) {
				array[j + 1] = array[j];
				j = j - 1;
			}
			array[j + 1] = cur;
		}
	}

	public static void main(String[] args) {

		InPlaceInsertionSort self = new InPlaceInsertionSort();

		// Create the test array :
		Integer[] arr = new Integer[100000];

		java.util.Random random = new java.util.Random();

		// generate random number and put them in the array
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
