package cs2321.sorting;

import cs2321.TimeComplexity;
import java.util.Arrays;

public class QuickSort<E extends Comparable<E>> implements Sorter<E> {

	
	@TimeComplexity("O(n^2)")
	public void sort(E[] array) {
		help(array, 0, array.length - 1);
	}

	public void help(E[] array, int min, int max) {
		if (array == null || array.length == 0)
			return;

		if (min >= max)
			return;

		int middle = min + (max - min) / 2;
		E pivot = array[middle];

		int i = min, j = max;
		while (i <= j) {
			while (array[i].compareTo(pivot) == -1) {
				i++;
			}

			while (array[j].compareTo(pivot) == 1) {
				j--;
			}

			if (i <= j) {
				E temp = array[i];
				array[i] = array[j];
				array[j] = temp;
				i++;
				j--;
			}
		}
		if (min < j)
			help(array, min, j);

		if (max > i)
			help(array, i, max);
	}

	public static void main(String... args) {
		QuickSort self = new QuickSort();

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
