package cs2321.sorting;

import cs2321.TimeComplexity;
import java.util.Arrays;

public class InPlaceSelectionSort<K extends Comparable<K>> implements Sorter<K> {

	/**
	 * sort - Perform an in-place selection sort
	 * @param array - Array to sort
	 */
	
	@TimeComplexity("O(n^2)")
	public void sort(K[] array) {
		for(int i = 0; i < array.length; i++){
			int minIndex = i;
			for(int j = i + 1; j < array.length; j ++){
				if(array[j].compareTo(array[minIndex]) == -1){
					minIndex = j;
				}
				if(minIndex > i){
					K temp = array[minIndex];
					
					array[minIndex] = array[i];
					array[i] = temp;
				}
			}
		}
	}
	
	public static void main(String[] args) {

		InPlaceSelectionSort self = new InPlaceSelectionSort();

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
