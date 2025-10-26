package cs2321;

import net.datastructures.*;

/**
 * 
 * @author Alex Stanage
 *
 * @param <K>
 * @param <V>
 */
public class AVL<K, V> extends BinarySearchTree<K, V> {
	// BSTNode----------------------------------------------------------------
	protected static class BSTNode<E> extends Node<E> {
		int aux = 0;

		BSTNode(E e, Node<E> parent, Node<E> leftChild, Node<E> rightChild) {
			super(e, parent, leftChild, rightChild);
		}

		public int getAux() {
			return aux;
		}

		public void setAux(int val) {
			aux = val;
		}
	}

	// End of BSTNode class----------------------------------------------------

	
	public int getAux(Position<Entry<K, V>> p) {
		return ((BSTNode<Entry<K, V>>) p).getAux();
	}

	public void setAux(Position<Entry<K, V>> p, int val) {
		((BSTNode<Entry<K, V>>) p).setAux(val);
	}

	protected Node<Entry<K, V>> createNode(Entry<K, V> e, Node<Entry<K, V>> parent, Node<Entry<K, V>> left,
			Node<Entry<K, V>> right) {
		return new BSTNode<>(e, parent, left, right);
	}
	
	private void relink(Node<Entry<K,V>> parent,Node<Entry<K,V>> child, boolean makeLeftChild){
		child.setParent(parent);
		if(makeLeftChild){
			parent.setLeft(child);
		}else{
			parent.setRight(child);
		}
	}
	
	public void rotate(Position<Entry<K,V>> p){
		Node<Entry<K,V>> x = validate(p);
		Node<Entry<K,V>> y = x.getParent();
		Node<Entry<K,V>> z = y.getParent();
		if(z == null){
			root = x;
			x.setParent(null);
		}else{
			relink(z,x,y == z.getLeft());
		}
		if(x == y.getLeft()){
			relink(y,x.getRight(), true);
			relink(x,y,false);
		}else{
			relink(y, x.getLeft(),false);
			relink(x,y,true);
		}
	}
	
	public Position<Entry<K,V>> restructure(Position<Entry<K,V>> p){
		Position<Entry<K,V>> y = parent(p);
		Position<Entry<K,V>> z = parent(y);
		if((p==right(y)) == ( y==right(z))){
			rotate(y);
			return y;
		}else{
			rotate(p);
			rotate(p);
			return p;
		}
	}

	public AVL() {
		super();
	}

	public AVL(DefaultComparator<K> comp) {
		super(comp);
	}

	public int height(Position<Entry<K, V>> v) {
		return getAux(v);
	}

	protected void recomputeHeight(Position<Entry<K, V>> p) {
		setAux(p, 1 + Math.max(height(left(p)), height(right(p))));
	}

	protected boolean isBalanced(Position<Entry<K, V>> p) {
		return Math.abs(height(left(p)) - height(right(p))) <= 1;
	}

	protected Position<Entry<K, V>> tallerChild(Position<Entry<K, V>> p) {
		if (height(left(p)) > height(right(p)))
			return left(p);
		if (height(left(p)) < height(right(p)))
			return right(p);
		if (isRoot(p))
			return left(p);
		if (p == left(parent(p)))
			return left(p);
		else
			return right(p);
	}

	protected void rebalance(Position<Entry<K, V>> p) {
		int oldHeight, newHeight;
		do{
			oldHeight = height(p);
			if(!isBalanced(p)){
				p = restructure(tallerChild(tallerChild(p)));
				recomputeHeight(left(p));
				recomputeHeight(right(p));
			}
			recomputeHeight(p);
			newHeight = height(p);
			p = parent(p);
		}
		while(oldHeight != newHeight && p != null);
	}

	protected void rebalanceInsert(Position<Entry<K, V>> p) {
		rebalance(p);
	}

	protected void rebalanceDelete(Position<Entry<K, V>> p) {
		if (!isRoot(p)) {
			rebalance(parent(p));
		}
	}
}
