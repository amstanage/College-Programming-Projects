/**
 * @author Alex Stanage 
 */
package cs2321;
import java.util.Iterator;

import net.datastructures.Position;
import net.datastructures.PositionalList;


public class DoublyLinkedList<E> implements PositionalList<E> {
	
	/**
	 * Here I set the head and tail nodes to be null sentinel nodes, and set the list to have a initial
	 */
	protected Node<E> head;
	protected Node<E> tail;
	protected int size = 0;

	/**
	 * This is a constructor for the doublylinkedlist object where i set the initial pointers to the sentinel node
	 */
	public DoublyLinkedList() {
		head = new Node<>(null, null, null);
		tail = new Node<>(null, head, null);
		head.nextNode(tail);
	}
	
	/**
	 * This method checks the position and returns it as a node
	 * @param p the position to be validated
	 * @return The node that was validated
	 * @throws IllegalArgumentException
	 */
	
	public static class Node<E> implements Position<E> {

		private Node<E> next;
		private Node<E> prev;
		private E element;

		public Node(E e, Node<E> p, Node<E> n) {
			element = e;
			prev = p;
			next = n;
		}

		public String toString() {
			String str = "" + this.getElement();
			return str;
		}

		public E getElement() throws IllegalStateException {
			if(next == null){
				throw new IllegalStateException("Invalid");
			}
			return element;
		}

		public Node<E> getPrevious(){
			return prev;
		}
		
		public Node<E> getNext(){
			return next;
		}
		
		public void setElement(E e){
			element = e;
		}
		
		public void prevNode(Node<E> p){
			prev = p; 
		}
		
		public void nextNode(Node<E> n){
			next = n;
		}
	}
	Node<E> check(Position<E> p)throws IllegalArgumentException{
		if(!(p instanceof Node)){
			throw new IllegalArgumentException("Invalid p");
		}
		Node<E> node = (Node<E>)p;
		if(node.getNext() == null){
			throw new IllegalArgumentException("p isn't in the list");
		}
		return node;
	}

	/**
	 * This method returns the node as a position
	 * @param n the node that will have it's position checked
	 * @return The node that was passed as a parameters position
	 */
	private Position<E> position(Node<E> n){
		if(n == head || n == tail){
			return null;
		}
		return n;
	}
	
	/**
	 * This method returns the size of the method
	 */
	@TimeComplexity("O(1)")
	@Override
	public int size() {
		return size;
	}
	
	/**
	 * This method returns a boolean value for whether or not the list is empty or not
	 */
	@TimeComplexity("O(1)")
	@Override
	public boolean isEmpty() {
		if (size == 0) {
			return true;
		} 
		else {
			return false;
		}
	}

	/**
	 * This method returns the first element in the list
	 */
	@TimeComplexity("O(1)")
	@Override
	public Position<E> first() {
		return position(head.getNext());
	}

	/**
	 * This method returns the last element in the list
	 */
	@TimeComplexity("O(1)")
	@Override
	public Position<E> last() {
		return position(tail.getPrevious());
	}

	/**
	 * This method returns the element before the position passed to it
	 * @param p Position in the DoublyLinkedList
	 * @return the element of the node before p
	 * @throws IllegalArgumentException
	 */
	@TimeComplexity("O(1)")
	@Override
	public Position<E> before(Position<E> p) throws IllegalArgumentException {
		Node<E> node = check(p);
		return position(node.getPrevious());
	}
	
	/**
	 * This method returns the element after the position passed to it
	 * @param p Position in the DoublyLinkedList
	 * @return The element off the node after p
	 * @throws IllegalArgumentException
	 */
	@TimeComplexity("O(1)")
	@Override
	public Position<E> after(Position<E> p) throws IllegalArgumentException {
		Node<E> node = check(p);
		return position(node.getNext());
	}
	
	/**
	 * This helper method adds element e to the doublyLinkedList between nodes
	 * @param e The element to be added
	 * @param prev The element that will be before the added element
	 * @param next The element that will be after the added element
	 * @return The node that holds the new node
	 */
	private Position<E> between(E e, Node<E> prev, Node<E> next){
		Node<E> temp = new Node<>(e, prev, next);
		prev.nextNode(temp);
		next.prevNode(temp);
		size += 1;
		return temp;
	}
	
	/**
	 * This method adds an element to the front of the list
	 * @param e The value of e to be added to the head of the DoublyLinkedList
	 * @return the element of the node that was added to the head of the DoublyLinkedList
	 */
	@TimeComplexity("O(1)")
	@Override
	public Position<E> addFirst(E e) {
		return between(e, head, head.getNext());
	}
	
	/**
	 * This method adds an element to the rear of the list
	 * @param e The value of e to be added to the tail of the DoublyLinkedList
	 * @return the element of n that was added to the tail of the DoublyLinkedList
	 */
	@TimeComplexity("O(1)")
	@Override
	public Position<E> addLast(E e) {
		return between(e, tail.getPrevious(), tail);
	}
	
	/**
	 * This method iterates through the list and adds an element before the position passed to it
	 * @param p The position in the DoublyLinkedList that will be added before
	 * @param e The value of the new value being added to the DoublyLinkedList
	 * @return The element of the newNode
	 * @throws IllegalArgumentException
	 */
	@TimeComplexity("O(1)")
	@Override
	public Position<E> addBefore(Position<E> p, E e) throws IllegalArgumentException {
		Node<E> n = check(p);
		return between(e, n.getPrevious(), n);
	}
	
	/**
	 * This method iterates through the list and adds an element after the position passed to it
	 * @param p The position that will be added after in the DoublyLinkedList\
	 * @param e The element of the new value being added to the ArrayList
	 * @throws IllegalArgumentException
	 */
	@TimeComplexity("O(1)")
	@Override
	public Position<E> addAfter(Position<E> p, E e) {
		Node<E> n = check(p);
		return between(e, n, n.getNext());
	}
	
	/**
	 * This method finds the position passed to it and sets the value of it to the element passed to it
	 * @param p The position that will be replaced in the DoublyLinkedList\
	 * @param e The element of the new value being added to the ArrayList
	 * @throws IllegalArgumentException
	 */
	@TimeComplexity("O(1)")
	@Override
	public E set(Position<E> p, E e) throws IllegalArgumentException {
		Node<E> n = check(p);
		E put = n.getElement();
		n.setElement(e);
		return put;
	}
	
	/**
	 * This element iterates through the list and removes the element at the position passed to it
	 * @param p The position in the DoublyLinkedList to be removed
	 * @return p The element of the new position p
	 * @throws IllegalArgumentException
	 */
	@TimeComplexity("O(1)")
	@Override
	public E remove(Position<E> p) throws IllegalArgumentException {
		Node<E> n = check(p);
		Node<E> prev = n.getPrevious();
		Node<E> next = n.getNext();
		prev.nextNode(next);
		next.prevNode(prev);
		size -= 1;
		E put = n.getElement();
		n.setElement(null);
		n.nextNode(null);
		n.prevNode(null);
		return put;
	}
	
	/**
	 * This method constructs an iterator for the DoublyLinkedList class
	 */
	@TimeComplexity("O(n)")
	@Override
	public Iterator<E> iterator() {		
		return new Iterator<E>() {
			Node<E> nextElement = head.getNext();
			Node<E> currentElement;

			@Override
			@TimeComplexity("O(1)")
			public boolean hasNext() {
				return nextElement != tail;
			}

			@Override
			@TimeComplexity("O(1)")
			public E next() {
				currentElement = nextElement;
				nextElement = nextElement.getNext();
				return currentElement.getElement();
			}

			@Override
			@TimeComplexity("O(1)")
			public void remove() {
				
			}
		};
	}
	
	/**
	 * This method returns the positons of the DoublyLinkedList from an iterator
	 */
	@TimeComplexity("O(n)")
	@Override
	public Iterable<Position<E>> positions() {
		return new Iterable<Position<E>>() {
			@Override
			public Iterator<Position<E>> iterator() {
				return new Iterator<Position<E>>() {
					Node<E> current = head;
					@Override
					public boolean hasNext() {
						return current.next != tail;
					}
					@Override
					public Position<E> next() {
						current = current.next;
						return current;
					}
					@Override
					public void remove() {
					}
				};
			}
		};
	}

	public String toString() {
		String ret = "";
		Node<E> here = head.next;
		while (here != tail) {
			ret = ret + " " + here.element.toString();
			here = here.next;
		}
		return "[" + ret + "]";
	}
	
	/**
	 * @author Alex Stanage
	 *
	 * @param <E>
	 */

}
