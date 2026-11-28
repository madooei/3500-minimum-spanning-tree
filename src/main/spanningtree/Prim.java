package spanningtree;

import graph.AdjacencyListGraph;
import graph.Graph;
import priorityqueue.ArrayHeap;
import priorityqueue.PriorityQueue;

/** Prim's algorithm: a minimum spanning tree grown from one vertex. */
public final class Prim {

  private Prim() {
    // This class should not be instantiated!
  }

  // Returns a minimum spanning tree of graph as a new graph, with every vertex
  // and each tree edge stored in both directions.
  // Assumes graph is not null, not empty, undirected, weighted, and connected.
  public static <V> Graph<V> minimumSpanningTree(Graph<V> graph) {
    Graph<V> tree = new AdjacencyListGraph<>();
    PriorityQueue<Edge<V>> frontier = new ArrayHeap<>();

    V first = graph.vertices().iterator().next();
    tree.addVertex(first);
    for (V neighbor : graph.neighbors(first)) {
      frontier.add(new Edge<>(first, neighbor, graph.weight(first, neighbor)));
    }

    int taken = 0;
    while (taken < graph.numVertices() - 1) {
      Edge<V> edge = frontier.peek();
      frontier.remove();
      if (tree.containsVertex(edge.to)) {
        continue;
      }

      tree.addVertex(edge.to);
      tree.addEdge(edge.from, edge.to, edge.weight);
      tree.addEdge(edge.to, edge.from, edge.weight);
      taken++;

      for (V neighbor : graph.neighbors(edge.to)) {
        if (!tree.containsVertex(neighbor)) {
          frontier.add(new Edge<>(edge.to, neighbor, graph.weight(edge.to, neighbor)));
        }
      }
    }
    return tree;
  }
}
