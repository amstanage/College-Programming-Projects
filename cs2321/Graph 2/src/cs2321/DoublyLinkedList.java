package cs2321;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

/**
 * @author Alex Stanage
 * CS2321 Spring 2016
 * Assignment 1
 */

import java.util.Iterator;

import net.datastructures.Position;
import net.datastructures.PositionalList;

public class DoublyLinkedList<E> implements PositionalList<E> {

	// nested node class-------------------------------------------------------
	public static class Node<E> implements Position<E> {
		private E element; // reference to element at this node
		private Node<E> previous;
		private Node<E> next;

		public Node(E e, Node<E> p, Node<E> n) {
			element = e;
			previous = p;
			next = n;
		}

		public E getElement() {
			return element;
		}

		public Node<E> getPrevious() {
			return previous;
		}

		public Node<E> getNext() {
			return next;
		}

		public void setElement(E e) {
			element = e;
		}

		public void setPrevious(Node<E> p) {
			previous = p;
		}

		public void setNext(Node<E> n) {
			next = n;
		}

	}

	// end of nested
	// class-----------------------------------------------------------------------

	// instance variables
	private Node<E> head; // head sentinel node
	private Node<E> tail; // tail sentinel node
	private int size = 0; // number of elements in list

	// Constructs a new empty
	// list------------------------------------------------------------------------
	public DoublyLinkedList() {
		head = new Node<>(null, null, null); // create head node
		tail = new Node<>(null, head, null); // create tail node
		head.setNext(tail); // the head is followed by the tail
	}

	// returns the number of elements in the
	// list-----------------------------------------------------------------------
	@TimeComplexity("O(1)")
	@Override
	public int size() {
		return size;
	}

	// returns true if the list size is 0 else
	// false------------------------------------------------------------------
	@TimeComplexity("O(1)")
	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	// returns the first element in the list-------------------------------
	@TimeComplexity("O(1)")
	@Override
	public Position<E> first() {
		if (isEmpty()) {
			return null;
		} else {
			return (Position<E>) (head.getNext());
		}
	}

	// returns the last element in the list--------------------------------
	@TimeComplexity("O(1)")
	@Override
	public Position<E> last() {

		return (Position<E>) (tail.getPrevious());
	}

	// returns position of the node previous to p-----------------------------
	@TimeComplexity("O(1)")
	@Override
	public Position<E> before(Position<E> p) throws IllegalArgumentException {
		Node<E> newNode = (Node<E>) p;

		return (Position<E>) (newNode.getPrevious());
	}

	// returns the position after p---------------------------------------------
	@TimeComplexity("O(1)")
	@Override
	public Position<E> after(Position<E> p) throws IllegalArgumentException {
		Node<E> newNode = (Node<E>) p;

		return (Position<E>) (newNode.getNext());
	}

	// adds new element to the beginning of list------------------------------
	@TimeComplexity("O(1)")
	@Override
	public Position<E> addFirst(E e) {
		
		Node<E> newNode = new Node<E>(e, null, null);
		newNode.setNext(head);
		head.setPrevious(newNode);
		head = newNode;
		size++;
		return (Position<E>) (newNode);
	}

	// adds element to the very end of the list------------------------------
	@TimeComplexity("O(1)")
	@Override
	public Position<E> addLast(E e) {
		Node<E> newNode = new Node<E>(e, null, null);
		newNode.setPrevious(tail);
		tail.setNext(newNode);
		tail = newNode;
		size++;
		return (Position<E>) (newNode);
	}

	// adds node before given position-------------------------------------

	@TimeComplexity("O(1)")
	@Override
	public Position<E> addBefore(Position<E> p, E e)
			throws IllegalArgumentException {
		Node<E> newNode = new Node<E>(e, null, null);
		Node<E> pNode = (Node<E>) p;

		newNode.setNext(pNode);
		newNode.setPrevious(pNode.getPrevious());
		pNode.setPrevious(newNode);
		pNode.getPrevious().setNext(newNode);
		size++;
		return (Position<E>) (newNode);
	}

	// adds node after given position --------------------------------------

	@TimeComplexity("O(1)")
	@Override
	public Position<E> addAfter(Position<E> p, E e)
			throws IllegalArgumentException {
		Node<E> newNode = new Node<E>(e, null, null);
		Node<E> pNode = (Node<E>) p;

		newNode.setPrevious(pNode);
		newNode.setNext(pNode.getNext());
		pNode.setNext(newNode);
		pNode.getNext().setPrevious(newNode);
		size++;
		return (Position<E>) (newNode);
	}

	// sets element at given position to value and returns old value-----------

	@TimeComplexity("O(1)")
	@Override
	public E set(Position<E> p, E e) throws IllegalArgumentException {
		E oldElement = p.getElement();
		((Node<E>) p).setElement(e);
		return oldElement;
	}

	// removes node at given position--------------------------------

	@TimeComplexity("O(1)")
	@Override
	public E remove(Position<E> p) throws IllegalArgumentException {
		E oldElement = p.getElement();
		Node<E> pNode = ((Node<E>) (p));

		pNode.getPrevious().setNext(pNode.getNext());
		pNode.getNext().setPrevious(pNode.getPrevious());
		pNode.setPrevious(null);
		pNode.setNext(null);

		size--;
		return oldElement;
	}

	// ---------------------------------------------------------------------------------

	@TimeComplexity("O(n)")
	@Override
	public Iterator<E> iterator() {

		return new DoublyLinkedListIterator();
	}

	// ---------------------------------------------------------------------------------

	@TimeComplexity("O(n)")
	@Override
	public Iterable<Position<E>> positions() {
		ArrayList<Position<E>> list = new ArrayList<Position<E>>();

		Node<E> temp = head;

		for (int i = 0; i < size; i++) {
			list.add(i, temp);
			temp = temp.getNext();
		}

		return (Iterable<Position<E>>) (list);
	}

	// ---------------------------------------------------------------------------------

	@TimeComplexity("O(n)")
	private class DoublyLinkedListIterator implements Iterator<E> {

		E[] array = (E[]) (new Object[size]);
		int index = 0;

		private DoublyLinkedListIterator() {
			Node<E> temp = head;
			for (int i = 0; i < size; i++) {
				array[i] = temp.getElement();
				temp = temp.getNext();
			}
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
		ArrayList<DoublyLinkedList<Integer>> a = new ArrayList<DoublyLinkedList<Integer>>();

		for (int i = 0; i < 5000; i++) {
			a.add(i, new DoublyLinkedList<Integer>());
			for (int j = 0; j < 100; j++) {
				a.get(i).addFirst(j);
			}
		}

		PrintWriter test4 = new PrintWriter(new File("test4.txt"));
		long start = 0;
		long stop = 0;

		for (int i = 0; i < 100; i++) {
			start = System.nanoTime();
			for (int j = 0; j < 5000; j++) {
				Position<Integer> cur = a.get(j).first();
				a.get(j).after(cur);
			}
			stop = System.nanoTime();
			// System.out.println(i + " " + (stop - start) / 5000);
			test4.println(i + " " + (stop - start) / 5000);
		}
		start = 0;
		stop = 0;
		test4.close();
		// ------------------------------------------------------------------------

		PrintWriter test5 = new PrintWriter(new File("test5.txt"));

		for (int i = 0; i < 200; i++) {
			ArrayList<DoublyLinkedList<Integer>> b = new ArrayList<DoublyLinkedList<Integer>>();

			for (int k = 0; k < 5000; k++) {
				b.add(k, new DoublyLinkedList<Integer>());
			}
			start = System.nanoTime();
			for (int j = 0; j < 5000; j++) {
				for (int k = 0; k < i; k++) {
					b.get(j).addFirst(0);
				}
			}
			stop = System.nanoTime();
			long total = (stop - start) / 5000;
			test5.println(i + " " + total);
		}
		test5.close();

		// --------------------------------------------------------------------------------

		PrintWriter test6 = new PrintWriter(new File("test6.txt"));

		for (int i = 0; i < 200; i++) {
			ArrayList<DoublyLinkedList<Integer>> c = new ArrayList<DoublyLinkedList<Integer>>();

			for (int k = 0; k < 5000; k++) {
				c.add(k, new DoublyLinkedList<Integer>());
			}
			start = System.nanoTime();
			for (int j = 0; j < 5000; j++) {
				for (int k = 0; k < i; k++) {
					c.get(j).addLast(0);
				}
			}
			stop = System.nanoTime();
			long total = (stop - start) / 5000;
			test6.println(i + " " + total);
		}
		test6.close();
	}

}
