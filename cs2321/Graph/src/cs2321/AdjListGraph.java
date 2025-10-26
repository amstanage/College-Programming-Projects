package cs2321;

import net.datastructures.*;

/**
 * @author Alex Stanage
 * @author CS2321 Instructor
 */
public class AdjListGraph<V, E> implements Graph<V, E> {

	private boolean isDir;
	private DoublyLinkedList<Vertex<V>> vertices = new DoublyLinkedList<>();
	private DoublyLinkedList<Edge<E>> edges = new DoublyLinkedList<>();

	public AdjListGraph(boolean directed) {
		isDir = directed;
	}

	public AdjListGraph() {
	}

	@TimeComplexity("O(min(deg(u),deg(v)))")
	public boolean areAdjacent(Vertex<V> u, Vertex<V> v) throws IllegalArgumentException {
		InnerVertex<V> v1 = (AdjListGraph<V, E>.InnerVertex<V>) validate(u);
		InnerVertex<V> v2 = (AdjListGraph<V, E>.InnerVertex<V>) validate(v);
		if (v1.getOutgoing().get(v2) != null) {
			return true;
		}
		return false;

	}

	@TimeComplexity("O(1)")
	public Iterable<Edge<E>> edges() {
		return edges;
	}

	@TimeComplexity("O(1)")
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public Vertex[] endVertices(Edge<E> e) throws IllegalArgumentException {
		InnerEdge<E> edge = (AdjListGraph<V, E>.InnerEdge<E>) validate(e);
		return edge.getEndpoints();
	}

	@TimeComplexity("O(1)")
	@SuppressWarnings("unchecked")
	public Iterable<Edge<E>> incidentEdges(Vertex<V> v) throws IllegalArgumentException {
		@SuppressWarnings("rawtypes")
		InnerVertex<V> vert = (InnerVertex) validate(v);
		return vert.getOutgoing().values();
	}

	@TimeComplexity("O(1)")
	public Edge<E> insertEdge(Vertex<V> u, Vertex<V> v, E o) throws IllegalArgumentException {
		if (getEdge(u, v) == null) {
			InnerEdge<E> e = new InnerEdge<>(u, v, o);
			e.setPosition(edges.addLast(e));
			InnerVertex<V> start = (AdjListGraph<V, E>.InnerVertex<V>) validate(u);
			InnerVertex<V> end = (AdjListGraph<V, E>.InnerVertex<V>) validate(v);
			start.getOutgoing().put(v, e);
			end.getIncoming().put(u, e);
			return e;
		} else {
			throw new IllegalArgumentException("Edge from u to v already exists");
		}
	}

	@TimeComplexity("O(1)")
	public Vertex<V> insertVertex(V o) {
		InnerVertex<V> vert = new InnerVertex<>(o, isDir);
		vert.setPosition(vertices.addLast(vert));
		return vert;
	}

	@TimeComplexity("O(1)")
	public int numEdges() {
		return edges.size();
	}

	@TimeComplexity("O(1)")
	public int numVertices() {
		return vertices.size();
	}

	@TimeComplexity("O(1)")
	public Vertex<V> opposite(Vertex<V> v, Edge<E> e) throws IllegalArgumentException {
		InnerEdge<E> edge = (AdjListGraph<V, E>.InnerEdge<E>) validate(e);
		Vertex<V>[] ends = edge.getEndpoints();
		if (ends[0] == v) {
			return ends[1];
		} else if (ends[1] == v) {
			return ends[0];
		} else {
			throw new IllegalArgumentException("v is not incident to this edge");
		}
	}

	@TimeComplexity("O(1)")
	public void removeEdge(Edge<E> e) throws IllegalArgumentException {
		InnerEdge<E> edge = (InnerEdge<E>)validate(e);
		if(edge != null) {
			edges.remove(edge.getPosition());
		}
	}

	@TimeComplexity("O(deg(v)")
	public void removeVertex(Vertex<V> v) throws IllegalArgumentException {
		InnerVertex<V> vert = (AdjListGraph<V, E>.InnerVertex<V>) validate(v);
		for (Edge<E> e : vert.getOutgoing().values()) {
			removeEdge(e);
		}
		for (Edge<E> e : vert.getIncoming().values()) {
			removeEdge(e);
		}
		vertices.remove(vert.getPosition());
	}

	@TimeComplexity("O(1)")
	@SuppressWarnings("unchecked")
	public E replace(Edge<E> p, E o) throws IllegalArgumentException {
		InnerEdge<E> edge = (AdjListGraph<V, E>.InnerEdge<E>) validate(p);
		edges.set(edge.getPosition(), (Edge<E>) o);
		return edge.getElement();
	}

	@TimeComplexity("O(1)")
	@SuppressWarnings("unchecked")
	public V replace(Vertex<V> p, V o) throws IllegalArgumentException {
		InnerVertex<V> vert = (AdjListGraph<V, E>.InnerVertex<V>) validate(p);
		vertices.set(vert.getPosition(), (Vertex<V>) o);
		return vert.getElement();
	}

	@TimeComplexity("O(1)")
	public Iterable<Vertex<V>> vertices() {
		return vertices;
	}

	@TimeComplexity("O(1)")
	@Override
	public int outDegree(Vertex<V> v) throws IllegalArgumentException {
		InnerVertex<V> vertex = (AdjListGraph<V, E>.InnerVertex<V>) validate(v);
		return vertex.getOutgoing().size();
	}

	@TimeComplexity("O(1)")
	@Override
	public int inDegree(Vertex<V> v) throws IllegalArgumentException {
		InnerVertex<V> vertex = (AdjListGraph<V, E>.InnerVertex<V>) validate(v);
		return vertex.getIncoming().size();
	}

	@TimeComplexity("O(1)")
	@Override
	public Iterable<Edge<E>> outgoingEdges(Vertex<V> v) throws IllegalArgumentException {
		InnerVertex<V> vertex = (AdjListGraph<V, E>.InnerVertex<V>) validate(v);
		return vertex.getOutgoing().values();
	}

	@TimeComplexity("O(1)")
	@Override
	public Iterable<Edge<E>> incomingEdges(Vertex<V> v) throws IllegalArgumentException {
		InnerVertex<V> vertex = (AdjListGraph<V, E>.InnerVertex<V>) validate(v);
		return vertex.getIncoming().values();
	}

	@TimeComplexity("O(1)")
	@Override
	public Edge<E> getEdge(Vertex<V> u, Vertex<V> v) throws IllegalArgumentException {
		InnerVertex<V> start = (AdjListGraph<V, E>.InnerVertex<V>) validate(u);
		return start.getOutgoing().get(v);
	}

	@TimeComplexity("O(1)")
	private Edge<E> validate(Edge<E> e) {
		if (e == null || !(e instanceof InnerEdge)) {
			throw new IllegalArgumentException("e is null or an inner edge");
		} else
			return e;
	}

	@TimeComplexity("O(1)")
	private Vertex<V> validate(Vertex<V> v) {
		if (v == null || !( v instanceof InnerVertex)) {
			throw new IllegalArgumentException("v is null or an inner vertex");
		} else {
			return v;
		}
	}

	// Nested Classes=========================================================

	@SuppressWarnings("hiding")
	public class InnerVertex<V> implements Vertex<V> {
		private V element;
		private Position<Vertex<V>> pos;
		private Map<Vertex<V>, Edge<E>> outgoing, incoming;

		/** Constructs a new InnerVertex instance storing the given element. */
		public InnerVertex(V elem, boolean graphIsDirected) {
			element = elem;
			outgoing = new HashMap<Vertex<V>, Edge<E>>();
			if (graphIsDirected) {
				incoming = new HashMap<Vertex<V>, Edge<E>>();
			} else
				incoming = outgoing;
		}

		public V getElement() {
			return element;
		}

		public void setPosition(Position<Vertex<V>> p) {
			pos = p;
		}

		public Position<Vertex<V>> getPosition() {
			return pos;
		}

		public Map<Vertex<V>, Edge<E>> getOutgoing() {
			return outgoing;
		}

		public Map<Vertex<V>, Edge<E>> getIncoming() {
			return incoming;
		}
	}
	// End of inner Vertex class------------------------------------

	@SuppressWarnings({ "hiding" })
	public class InnerEdge<E> implements Edge<E> {
		private E element;
		private Position<Edge<E>> pos;
		private Vertex<V>[] endpoints;

		@SuppressWarnings("unchecked")
		public InnerEdge(Vertex<V> u, Vertex<V> v, E elem) {
			element = elem;
			endpoints = (Vertex<V>[]) new Vertex[] { u, v };
		}

		public E getElement() {
			return element;
		}

		public Vertex<V>[] getEndpoints() {
			return endpoints;
		}

		public void setPosition(Position<Edge<E>> p) {
			pos = p;
		}

		public Position<Edge<E>> getPosition() {
			return pos;
		}
		// End of InnerEdgeClass---------------------------------

	}

	public static void main(String... args) {

	}

}
