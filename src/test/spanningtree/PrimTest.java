package spanningtree;

import graph.Graph;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** Runs the minimum spanning tree scenarios against Prim's algorithm. */
public class PrimTest extends MinimumSpanningTreeTest {

  @Override
  protected Graph<Integer> minimumSpanningTree(Graph<Integer> graph) {
    return Prim.minimumSpanningTree(graph);
  }

  @Test
  public void treePutsEachUndirectedEdgeOnTheFrontierOnce() {
    // The example graph has 7 undirected edges, stored as 14 directed edges.
    // An edge to a vertex already in the tree never goes on the frontier.
    CountingGraph graph = new CountingGraph();
    addExampleEdges(graph);
    Prim.minimumSpanningTree(graph);
    assertEquals(7, graph.weightCalls);
  }
}
