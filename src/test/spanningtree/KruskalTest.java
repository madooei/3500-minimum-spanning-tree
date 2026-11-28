package spanningtree;

import graph.Graph;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** Runs the minimum spanning tree scenarios against Kruskal's algorithm. */
public class KruskalTest extends MinimumSpanningTreeTest {

  @Override
  protected Graph<Integer> minimumSpanningTree(Graph<Integer> graph) {
    return Kruskal.minimumSpanningTree(graph);
  }

  @Test
  public void treeCollectsEachUndirectedEdgeOnce() {
    // The example graph has 7 undirected edges, stored as 14 directed edges.
    // Each undirected edge is collected from one end only.
    CountingGraph graph = new CountingGraph();
    addExampleEdges(graph);
    Kruskal.minimumSpanningTree(graph);
    assertEquals(7, graph.weightCalls);
  }
}
