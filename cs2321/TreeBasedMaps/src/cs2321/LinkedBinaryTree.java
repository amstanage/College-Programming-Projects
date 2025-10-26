/**
 * 
 */
package cs2321;

import java.util.Iterator;

import net.datastructures.BinaryTree;
import net.datastructures.Position;

/**
 * @author Alex Stanage
 * 
 * @param E
 *
 */
public class LinkedBinaryTree<E> implements BinaryTree<E> {
	// Nested Node Class-----------------------------------------
	public static class Node<E> implements Position<E> {
		private E element;
		private Node<E> parent;
		private Node<E> left;
		private Node<E> right;

		public Node(E e, Node<E> above, Node<E> leftChild, Node<E> rightChild) {
			element = e;
			parent = above;
			left = leftChild;
			right = rightChild;
		}

		// accessor methods
		public E getElement() {
			return element;
		}

		public Node<E> getParent() {
			return parent;
		}

		public Node<E> getLeft() {
			return left;
		}

		public Node<E> getRight() {
			return right;
		}

		// updater methods
		public void setElement(E e) {
			element = e;
		}

		public void setParent(Node<E> parentNode) {
			parent = parentNode;
		}

		public void setLeft(Node<E> leftChild) {
			left = leftChild;
		}

		public void setRight(Node<E> rightChild) {
			right = rightChild;
		}
	}
	// End of Nested Node class------------------------------------

	// create a new node storing element e
	protected Node<E> createNode(E e, Node<E> parent, Node<E> left, Node<E> right) {
		return new Node<E>(e, parent, left, right);
	}

	// class instance variables
	private int size;
	protected Node<E> root = null;

	public LinkedBinaryTree() {
		size = 0;
	}

	public LinkedBinaryTree(DefaultComparator<E> comp) {
		size = 0;
		comp = new DefaultComparator<E>();
	}

	protected Node<E> validate(Position<E> p) throws IllegalArgumentException {
		if (!(p instanceof Node)) {
			throw new IllegalArgumentException("Not a valid position type");
		}
		Node<E> node = (Node<E>) p;
		if (node.getParent() == node) {
			throw new IllegalArgumentException("p is no longer in the tree");
		}
		return node;
	}

	public E set(Position<E> p, E e) throws IllegalArgumentException {
		Node<E> node = validate(p);
		E temp = node.getElement();
		node.setElement(e);
		return temp;
	}

	// create a new root node and return new root
	public Position<E> addRoot(E e) {
		if (!isEmpty())
			throw new IllegalStateException("Tree is not empty");
		root = createNode(e, null, null, null);
		size = 1;
		return root;
	}

	@TimeComplexity("O(1)")
	@Override
	public Position<E> root() {
		return root;
	}

	@TimeComplexity("O(1)")
	@Override
	public Position<E> parent(Position<E> p) throws IllegalArgumentException {
		Node<E> node = validate(p);
		return node.getParent();
	}

	@TimeComplexity("O(Cp + 1)")
	@Override
	public Iterable<Position<E>> children(Position<E> p) throws IllegalArgumentException {
		ArrayList<Position<E>> snapshot = new ArrayList<>();
		if (left(p) != null) {
			snapshot.add(size, left(p));
		}
		if (right(p) != null) {
			snapshot.add(size, right(p));
		}
		return snapshot;
	}

	@TimeComplexity("O(1)")
	@Override
	public int numChildren(Position<E> p) throws IllegalArgumentException {
		int num = 0;
		if (left(p) != null) {
			num++;
		}
		if (right(p) != null) {
			num++;
		}
		return num;
	}

	@TimeComplexity("O(1)")
	@Override
	public boolean isInternal(Position<E> p) throws IllegalArgumentException {
		return numChildren(p) > 0;
	}

	@TimeComplexity("O(1)")
	@Override
	public boolean isExternal(Position<E> p) throws IllegalArgumentException {
		return numChildren(p) == 0;
	}

	@TimeComplexity("O(1)")
	@Override
	public boolean isRoot(Position<E> p) throws IllegalArgumentException {
		return p == root();
	}

	@TimeComplexity("O(1)")
	@Override
	public int size() {
		return size;
	}

	@TimeComplexity("O(1)")
	@Override
	public boolean isEmpty() {
		return (size == 0);
	}

	private class ElementIterator implements Iterator<E> {
		Iterator<Position<E>> posIter = positions().iterator();

		public boolean hasNext() {
			return posIter.hasNext();
		}

		public E next() {
			return posIter.next().getElement();
		}

		public void remove() {
			posIter.remove();
		}
	}

	@Override
	public Iterator<E> iterator() {
		return new ElementIterator();
	}

	private void preorderSubtree(Position<E> p, ArrayList<Position<E>> snapshot) {
		snapshot.add(size(), p);
		for (Position<E> a : children(p)) {
			preorderSubtree(a, snapshot);
		}
	}

	public Iterable<Position<E>> preorder() {
		ArrayList<Position<E>> snapshot = new ArrayList<Position<E>>();
		if (!isEmpty()) {
			preorderSubtree(root(), snapshot);
		}
		return snapshot;
	}

	@Override
	public Iterable<Position<E>> positions() {
		return preorder();
	}

	@Override
	public Position<E> left(Position<E> p) throws IllegalArgumentException {
		Node<E> node = validate(p);
		return node.getLeft();
	}

	@Override
	public Position<E> right(Position<E> p) throws IllegalArgumentException {
		Node<E> node = validate(p);
		return node.getRight();
	}

	@Override
	public Position<E> sibling(Position<E> p) throws IllegalArgumentException {
		Position<E> parent = parent(p);
		if (parent == null)
			return null;
		if (p == left(parent)) {
			return right(parent);
		} else {
			return left(parent);
		}
	}

	/*
	 * insert as the left child of P to contain the element e, return the newly
	 * inserted node
	 */
	public Position<E> insertLeft(Position<E> p, E e) throws IllegalArgumentException {
		Node<E> parent = validate(p);
		if (parent.getLeft() != null)
			throw new IllegalArgumentException("p already has a left child");
		Node<E> left = createNode(e, parent, null, null);
		parent.setLeft(left);
		size++;
		return left;
	}

	/*
	 * insert as the right child of P to contain the element e, return the newly
	 * inserted node
	 */
	public Position<E> insertRight(Position<E> p, E e) throws IllegalArgumentException {
		Node<E> parent = validate(p);
		if (parent.getRight() != null)
			throw new IllegalArgumentException("p already has a right child");
		Node<E> right = createNode(e, parent, null, null);
		parent.setRight(right);
		size++;
		return right;
	}

	/* remove p if p has at most one child and return p's parent */
	@SuppressWarnings("unchecked")
	public Position<E> remove(Position<E> p) throws IllegalArgumentException {
		Node<E> node = validate(p);
		if (numChildren(p) == 2)
			throw new IllegalArgumentException("p has two children");
		Node<E> child = (node.getLeft() != null ? node.getLeft() : node.getRight());
		if (child != null) {
			child.setParent(node.getParent());
		}
		if (node == root) {
			root = child;
		} else {
			Node<E> parent = node.getParent();
			if (node == parent.getLeft()) {
				parent.setLeft(child);
			} else {
				parent.setRight(child);
			}
		}
		size--;
		E temp = node.getElement();
		node.setElement(null);
		node.setLeft(null);
		node.setRight(null);
		node.setParent(node);
		return (Position<E>) temp;
	}
}
