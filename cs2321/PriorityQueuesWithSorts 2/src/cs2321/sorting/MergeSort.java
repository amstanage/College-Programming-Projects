package cs2321.sorting;

import cs2321.TimeComplexity;
import java.util.Arrays;

public class MergeSort<E extends Comparable<E>> implements Sorter<E> {

	@TimeComplexity("O(nlog(n))")
	public void sort(E[] array) {
		int i = array.length;
		if (i < 2) {
			return;
		}
		int midPoint = i / 2;
		E[] array1 = Arrays.copyOfRange(array, 0, midPoint);
		E[] array2 = Arrays.copyOfRange(array, midPoint, i);
		sort(array1);
		sort(array2);
		merge(array1, array2, array);
	}

	public void merge(E[] a1, E[] a2, E[] a3) {
		int i = 0;
		int j = 0;

		while (i + j < a3.length) {
			if (j == a2.length || (i < a1.length && (a1[i].compareTo(a2[j])) == -1)) {
				a3[i + j] = a1[i++];
			} else {
				a3[i + j] = a2[j++];
			}
		}
	}

	public static void main(String... args) {
		MergeSort self = new MergeSort();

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
