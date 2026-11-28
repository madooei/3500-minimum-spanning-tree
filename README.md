# Minimum Spanning Trees

The code for the chapter on minimum spanning trees: Prim's algorithm, which grows the tree from one vertex, and Kruskal's algorithm, which takes the cheapest edges that do not create a cycle. Both use the same `Edge` class and a priority queue of edges, both return the tree as a graph, and they share one JUnit suite. The hash set has its own suite.

## Prerequisites

- JDK 17+ (JUnit 6 requires it).
- The JUnit jar is already vendored in `lib/`; there is nothing to download.

## Repository layout

```plaintext
code/
  README.md
  .gitignore
  lib/
    junit-platform-console-standalone-6.1.0.jar
  src/
    main/
      spanningtree/
        Edge.java                     # an undirected edge, ordered by weight
        Prim.java                     # minimumSpanningTree, grown from one vertex
        Kruskal.java                  # minimumSpanningTree, from the cheapest edges
      graph/
        Graph.java                    # unchanged copy of the Graph ADT
        AdjacencyListGraph.java       # unchanged copy of the implementation from the chapter on graphs
      priorityqueue/
        PriorityQueue.java            # unchanged copy of the course PriorityQueue ADT
        ArrayHeap.java                # unchanged copy of the heap from the chapter on binary heaps
      search/
        BreadthFirst.java             # unchanged copy of the search from the chapter on graph search
      queue/
        Queue.java                    # unchanged copy of the course Queue ADT
        LinkedQueue.java              # unchanged copy of the course linked queue
      set/
        Set.java                      # unchanged copy of the course Set ADT
        HashSet.java                  # a hash set with separate chaining, copied from the chapter on separate chaining
      map/
        Map.java                      # unchanged copy of the course Map ADT
        HashMap.java                  # unchanged copy of the course hash table
      demo/
        PrimDemo.java
        KruskalDemo.java
    test/
      spanningtree/
        MinimumSpanningTreeTest.java  # the scenarios both algorithms share
        PrimTest.java                 # runs them against Prim, plus Prim's own tests
        KruskalTest.java              # runs them against Kruskal, plus Kruskal's own tests
      set/
        SetTest.java                  # unchanged copy of the course Set contract suite
        HashSetTest.java              # runs it against HashSet
  scripts/
    test.sh                           # compile and run the JUnit tests
    run.sh                            # compile and run one demo
```

## How to compile and run

- `scripts/test.sh` — compiles everything and runs the full JUnit suite.
- `scripts/test.sh spanningtree.PrimTest` — compiles everything and runs only that test class.
- `scripts/run.sh demo.PrimDemo` — compiles everything and runs that one demo. Every class you implement has its own demo.

## Contents

- `spanningtree.Edge` — an undirected edge with its two ends and its weight. `compareTo` orders edges by weight.
- `spanningtree.Prim` — `minimumSpanningTree` returns a minimum spanning tree as a graph, grown from the first vertex the graph gives. The frontier is an `ArrayHeap` of the edges that leave the tree. An edge whose other end is already in the tree is skipped. The loop stops once it has taken $|V| - 1$ edges.
- `spanningtree.Kruskal` — `minimumSpanningTree` returns a minimum spanning tree as a graph. It collects each undirected edge once into an `ArrayHeap`, adds every vertex to the tree, and takes the edges from the cheapest to the costliest. It skips an edge when `BreadthFirst.search` on the tree reaches its other endpoint. The loop stops once it has taken $|V| - 1$ edges.
- `spanningtree.MinimumSpanningTreeTest` — the scenarios both algorithms share. Both algorithms assume the graph is not null, not empty, undirected, weighted, and connected. `PrimTest` and `KruskalTest` each run the scenarios against one algorithm, and each adds a test that only that algorithm has.
- `set.HashSet` — the hash set from the chapter on separate chaining, copied unchanged. `set.HashSetTest` is copied with it.
- `demo.PrimDemo` — runs `Prim.minimumSpanningTree` on the chapter's six-vertex example graph.
- `demo.KruskalDemo` — runs `Kruskal.minimumSpanningTree` on the same graph.
