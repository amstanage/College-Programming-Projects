/**
 * @author Alex Stanage
 * 
 * 
 * The ArrayList class is an implementation of the Java ArrayList data structure
 */
package cs2321;

import java.io.FileNotFoundException;
import java.util.Iterator;

import net.datastructures.List;

public class ArrayList<E> implements List<E> {

	private E[] array;
	private int size;
	private int index;

	/**
	 * This is a constructor for my new ArrayList object
	 */	
	@SuppressWarnings("unchecked")
	public ArrayList() {
		array = (E[]) new Object[16];
		size = 0;
		index = 0;
	}

	/**
	 * This method returns the size of the ArrayList Object
	 * @return the size of the ArrayList
	 */
	@TimeComplexity("O(1)")
	@Override
	public int size() {
		return size;
	}

	/**
	 * This method returns a boolean value whether the list is empty or not
	 * @return a boolean value depending on whether the ArrayList is empty or not
	 */
	@TimeComplexity("O(1)")
	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	/**
	 * his method is a getter method that returns the value of a position in the arraylist
	 * @param i A position in the ArrayList
	 * @return The position I in the ArrayList
	 * @throws IndexOutOfBoundsException
	 */
	@TimeComplexity("O(1)")
	@Override
	public E get(int i) throws IndexOutOfBoundsException {
		if(i >= size || i < 0) {
			throw new IndexOutOfBoundsException("O");
		}
		return array[i];
	}

	/**
	 * This method is a setter method that sets the value of a position in the arraylist
	 * @param i The position of the ArrayList that is to be replaced
	 * @param e The value that will be replacing the value at position i in the ArrayList
	 * @return the value that will be replaced in the ArrayList
	 * @throws IndexOutOfBoundsException
	 */
	@TimeComplexityAmortized("O(1)")
	@Override
	public E set(int i, E e) throws IndexOutOfBoundsException {
		if(i >= size || i < 0) {
			throw new IndexOutOfBoundsException("O");
		}
		E value = array[i];
		array[i] = e;
		return value;
	}

	/**
	 * This method adds a new value to a position in the arraylist
	 * @param i The position in the ArrayList that will be added to
	 * @param e The new value to be added to the ArrayList
	 * @throws IndexOutOfBoundsException
	 */
	@SuppressWarnings("unchecked")
	@TimeComplexity("O(n)")
	@Override
	public void add(int i, E e) throws IndexOutOfBoundsException {
		if(i > size || i < 0) {
			throw new IndexOutOfBoundsException("O");
		}
		if(size < array.length){
			for(int j = size; j > i; j -= 1){
				array[j] = array[j - 1];
			}
		}
		else if(size == array.length) {
			E[] arrayTwo = (E[]) new Object[array.length * 2];
			for (int j = 0; j < i; j += 1) {
				arrayTwo[j] = array[j];
			}
			for (int j = i; i < size; i += 1) {
				arrayTwo[j + 1] = array[j];
			}
			array = arrayTwo;
		}
		array[i] = e;
		size += 1;
	}

	/**
	 * This method removes an element from a position in the arrayList
	 * @param i The position in the ArrayList to be removed
	 * @return return the value of the element to be replaced
	 * @throws IndexOutOfBoundsException
	 */
	@TimeComplexity("O(n)")
	@Override
	public E remove(int i) throws IndexOutOfBoundsException {
		if(i >= size || i < 0) {
			throw new IndexOutOfBoundsException("O");
		}
		E val = array[i];
		for (int j = i; j < size - 1; j++) {
			array[j] = array[j + 1];
		}
		array[size - 1] = null;
		size--;
		return val;
	}

	/**
	 * This method calls the iterator class that I made in the seperate java class file ArrayListIterator
	 * @return The iterator object
	 */
	@TimeComplexity("O(1)")
	@Override
	public Iterator<E> iterator() {
		   return new Iterator<E>() {
		      @Override
		      @TimeComplexity("O(1)")
		      public boolean hasNext() {
		         return index < size;
		      }

		      @Override
		      @TimeComplexity("O(1)")
		      public E next() {
		         index++;
		         return array[index - 1];
		      }

		      @Override
		      @TimeComplexity("O(1)")
		      public void remove() {
		         array[size - 1] = null;
		         size--;
		      }
		   };
		}

	public String toString(){
		String str = "[";
		int i;
		for(i = 0; i < size - 1; i++){
			str += array[i] + ", ";
		}
		str += array[i] + "]";
		return str;
	}

	public static void main(String[] args) throws FileNotFoundException{
		//ArrayList list = new ArrayList();
	}
}
