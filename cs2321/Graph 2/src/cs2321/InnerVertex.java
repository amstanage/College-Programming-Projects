package cs2321;

import net.datastructures.Edge;
import net.datastructures.Map;
import net.datastructures.Position;
import net.datastructures.Vertex;

public class InnerVertex<V, E> implements Vertex<V> {
	private V element;
	private Position<Vertex<V>> pos;
	private Map<Vertex<V>, Edge<E>> outgoing, incoming;

	/** Constructs a new InnerVertex instance storing the given element. */
	@SuppressWarnings("unchecked")
	public InnerVertex(V elem, boolean graphIsDirected) {
		element = elem;
		outgoing = (Map<Vertex<V>, Edge<E>>) new HashMap<>();
		if (graphIsDirected) {
			incoming = (Map<Vertex<V>, Edge<E>>) new HashMap<>();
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
	// End of inner Vertex class--------------------------

	@SuppressWarnings("unused")
	private class InnerEdge<E> implements Edge<E> {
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

	public static void main(String[] args) {

	}

}
