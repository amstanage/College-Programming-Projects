package cs2321.sorting;

import cs2321.TimeComplexity;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Arrays;

public class InPlaceHeapSort<K extends Comparable<K>> implements Sorter<K> {

	/**
	 * sort - Perform an in-place heap sort
	 * 
	 * @param array
	 *            - Array to sort
	 */

	@TimeComplexity("O(nlogn)")
	public void sort(K[] array) {
		for (int i = 1; i < array.length; i++) {
			// add to heap
			int temp = i;
			int temp2 = (temp - 1) / 2;
			while (temp > 0 && array[temp2].compareTo(array[temp]) == -1) {
				swap(array, temp, temp2);
				temp = temp2;
				temp2 = (temp - 1) / 2;
			}

		}

		for (int i = array.length - 1; i > 0; i--) {
			swap(array, 0, i);
			int temp = 0;
			int left = (temp << 1) + 1;
			int right = (temp << 1) + 2;
			int min;
			int max;

			while (right < i || left < i) {
				if (left >= i) {
					if (array[temp].compareTo(array[right]) == -1) {
						swap(array, temp, right);
						temp = right;
					} else {
						break;
					}
				} else if (right >= i) {
					if (array[temp].compareTo(array[left]) == -1) {
						swap(array, temp, left);
						temp = left;
					} else {
						break;
					}
				} else {
					if (array[left].compareTo(array[right]) == -1) {
						min = left;
					} else {
						min = right;
					}
					if (left == min) {
						max = right;
					} else {
						max = left;
					}
					if (array[temp].compareTo(array[min]) == -1) {
						swap(array, temp, max);
						temp = max;
					} else {

						break;

					}
				}
				left = (temp << 1) + 1;
				right = (temp << 1) + 2;
			}

		}
	}

	void swap(K[] array, int idx1, int idx2) {
		K tmp = array[idx1];
		array[idx1] = array[idx2];
		array[idx2] = tmp;
	}

	public static void main(String[] args) throws FileNotFoundException {

		InPlaceHeapSort<Integer> self = new InPlaceHeapSort<Integer>();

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
