package cs2321;

import net.datastructures.Entry;
import net.datastructures.Position;
import net.datastructures.SortedMap;

/**
 * 
 * @author Alex Stanage
 *
 * @param <K>
 * @param <V>
 */
public class BinarySearchTree<K, V> extends LinkedBinaryTree<Entry<K, V>> implements SortedMap<K, V> {

	protected LinkedBinaryTree<Entry<K, V>> tree = new LinkedBinaryTree<Entry<K, V>>();

	public BinarySearchTree() {
		super();
		tree.addRoot(null);
	}

	@SuppressWarnings("unchecked")
	public BinarySearchTree(DefaultComparator<K> comp) {
		super((DefaultComparator<Entry<K, V>>) comp);
		tree.addRoot(null);
		comp = new DefaultComparator<K>();
	}

	private Position<Entry<K, V>> treeSearch(Position<Entry<K, V>> p, K key) {
		if (isExternal(p)) {
			return p;
		}
		int comp = compare(key, p.getElement());
		if (comp == 0) {
			return p;
		} else if (comp < 0) {
			return treeSearch(left(p), key);
		} else {
			return treeSearch(right(p), key);
		}
	}

	@SuppressWarnings("unchecked")
	private int compare(K key, Entry<K, V> element) {
		return ((Comparable<K>) key).compareTo((K) element.getKey());
	}

	protected void rebalanceInsert(Position<Entry<K, V>> p) {
	}

	protected void rebalanceAccess(Position<Entry<K, V>> p) {
	}

	protected void rebalanceDelete(Position<Entry<K, V>> p) {
	}

	private void expandExternal(Position<Entry<K, V>> p, Entry<K, V> entry) {
		tree.set(p, entry);
		tree.insertLeft(p, null);
		tree.insertRight(p, null);
	}

	protected Position<Entry<K, V>> treeMax(Position<Entry<K, V>> p) {
		Position<Entry<K, V>> run = p;
		while (isInternal(run)) {
			run = right(run);
		}
		return parent(run);
	}

	public Position<Entry<K, V>> root() {
		return tree.root();
	}

	@TimeComplexity("O(h)")
	@Override
	public V get(K key) {
		Position<Entry<K, V>> p = treeSearch(root(), key);
		rebalanceAccess(p);
		if (isExternal(p)) {
			return null;
		}
		return p.getElement().getValue();
	}

	@TimeComplexity("O(h)")
	@Override
	public V put(K key, V value) {
		Entry<K, V> newEntry = new MapEntry<>(key, value);
		Position<Entry<K, V>> p = treeSearch(root(), key);
		if (isExternal(p)) {
			expandExternal(p, newEntry);
			rebalanceInsert(p);
			return null;
		} else {
			V old = p.getElement().getValue();
			set(p, newEntry);
			rebalanceAccess(p);
			return old;
		}
	}

	@SuppressWarnings("unused")
	@TimeComplexity("O(h)")
	@Override
	public V remove(K key) {
		Position<Entry<K, V>> p = treeSearch(root(), key);
		if (isExternal(p)) {
			rebalanceAccess(p);
			return null;
		} else {
			V old = p.getElement().getValue();
			if (isInternal(left(p)) && isInternal(right(p))) {
				Position<Entry<K, V>> replacement = treeMax(left(p));
				set(p, replacement.getElement());
			}
			Position<Entry<K, V>> one = (isExternal(left(p)) ? left(p) : right(p));
			Position<Entry<K, V>> sibling = sibling(one);
			remove(one);
			remove(p);
			rebalanceDelete(p);
			return old;
		}
	}

	@TimeComplexity("O(n)")
	@Override
	public Iterable<K> keySet() {
		return null;
	}

	@TimeComplexity("O(n)")
	@Override
	public Iterable<V> values() {
		return null;
	}

	@SuppressWarnings("unchecked")
	@TimeComplexity("O(n)")
	@Override
	public Iterable<Entry<K, V>> entrySet() {
		ArrayList<Entry<K, V>> buffer = new ArrayList<Entry<K, V>>();
		for (Entry<K, V> p : tree) {
			if (isInternal((Position<Entry<K, V>>) p))
				buffer.add(size(), ((Position<Entry<K, V>>) p).getElement());
		}
		return buffer;
	}

	@TimeComplexity("O(h)")
	@Override
	public Entry<K, V> firstEntry() {
		return null;
	}

	@SuppressWarnings("unchecked")
	@TimeComplexity("O(h)")
	@Override
	public Entry<K, V> lastEntry() {
		if (isEmpty())
			return null;
		return (Entry<K, V>) treeMax((Position<Entry<K, V>>) root.getElement());
	}

	@SuppressWarnings("unchecked")
	@TimeComplexity("O(h)")
	@Override
	public Entry<K, V> ceilingEntry(K key) throws IllegalArgumentException {
		if (key == null)
			throw new NullPointerException("argument to ceiling() is null");
		if (isEmpty())
			throw new IllegalArgumentException("called ceiling() with empty symbol table");
		@SuppressWarnings("rawtypes")
		Node<?> x = ceiling((cs2321.LinkedBinaryTree.Node) root(), key);
		if (x == null)
			return null;
		else
			return (Entry<K, V>) x.getElement();
	}

	@SuppressWarnings("unchecked")
	private Node<?> ceiling(Node<?> x, K key) {
		if (x == null)
			return null;
		int comp = ((Comparable<K>) key).compareTo((K) x.getElement());
		if (comp == 0)
			return x;
		if (comp < 0) {
			Node<?> y = ceiling(x.getLeft(), key);
			if (y != null)
				return y;
			else
				return x;
		}
		return ceiling(x.getRight(), key);
	}

	@TimeComplexity("O(h)")
	@Override
	public Entry<K, V> floorEntry(K key) throws IllegalArgumentException {
		Position<Entry<K, V>> p = treeSearch(root(), key);
		if (isInternal(p) && isInternal(left(p))) {
			return treeMax(left(p)).getElement();
		}
		while (!isRoot(p)) {
			if (p == right(parent(p))) {
				return parent(p).getElement();
			} else {
				p = parent(p);
			}
		}
		return null;
	}

	@TimeComplexity("O(h)")
	@Override
	public Entry<K, V> lowerEntry(K key) throws IllegalArgumentException {
		Position<Entry<K, V>> p = treeSearch(root(), key);
		if (isInternal(p) && isInternal(left(p))) {
			return treeMax(left(p)).getElement();
		}
		while (!isRoot(p)) {
			if (p == right(parent(p))) {
				return parent(p).getElement();
			} else {
				p = parent(p);
			}
		}
		return null;
	}

	@TimeComplexity("O(h)")
	@Override
	public Entry<K, V> higherEntry(K key) throws IllegalArgumentException {
		return null;
	}

	@SuppressWarnings("unchecked")
	@TimeComplexity("O(s + h)")
	@Override
	public Iterable<Entry<K, V>> subMap(K fromKey, K toKey) throws IllegalArgumentException {
		ArrayList<Entry<K, V>> buffer = new ArrayList<Entry<K, V>>();
		if (compare(fromKey, (Entry<K, V>) toKey) < 0) {
			subMapRecourse(fromKey, toKey, root(), buffer);
		}
		return buffer;
	}

	private void subMapRecourse(K fromKey, K toKey, Position<Entry<K, V>> p, ArrayList<Entry<K, V>> buffer) {
		if (isInternal(p)) {
			if (compare(fromKey, p.getElement()) > 0) {
				subMapRecourse(fromKey, toKey, right(p), buffer);
			} else {
				subMapRecourse(fromKey, toKey, left(p), buffer);
				if (compare(toKey, p.getElement()) > 0) {
					buffer.add(size(), p.getElement());
					subMapRecourse(fromKey, toKey, right(p), buffer);
				}
			}
		}
	}

}
