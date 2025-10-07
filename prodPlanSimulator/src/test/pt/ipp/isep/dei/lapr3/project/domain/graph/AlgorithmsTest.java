package pt.ipp.isep.dei.lapr3.project.domain.graph;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.lapr3.project.domain.graph.map.MapGraph;

import static org.junit.jupiter.api.Assertions.*;

class AlgorithmsTest {
    private MapGraph<String, Integer> graph;

    @BeforeEach
    void setUp() {
        graph = new MapGraph<>(true); // Grafo direcionado
    }

    @Test
    void testDetectCycleDFS_SimpleCycle() {
        // Grafo com um ciclo simples: A -> B -> A
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "A", 1);

        boolean[] visited = new boolean[graph.numVertices()];
        boolean[] recursionStack = new boolean[graph.numVertices()];

        assertTrue(Algorithms.detectCycleDFS(graph, "A", visited, recursionStack),
                "Should detect a simple cycle (A -> B -> A).");
    }

    @Test
    void testDetectCycleDFS_NoCycle() {
        // Grafo sem ciclos: A -> B -> C
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 1);

        boolean[] visited = new boolean[graph.numVertices()];
        boolean[] recursionStack = new boolean[graph.numVertices()];

        assertFalse(Algorithms.detectCycleDFS(graph, "A", visited, recursionStack),
                "Should not detect any cycle.");
    }

    @Test
    void testDetectCycleDFS_ComplexCycle() {
        // Grafo com um ciclo complexo: A -> B -> C -> A
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 1);
        graph.addEdge("C", "A", 1);

        boolean[] visited = new boolean[graph.numVertices()];
        boolean[] recursionStack = new boolean[graph.numVertices()];

        assertTrue(Algorithms.detectCycleDFS(graph, "A", visited, recursionStack),
                "Should detect a complex cycle (A -> B -> C -> A).");
    }

    @Test
    void testDetectCycleDFS_DisconnectedGraph() {
        // Grafo desconexo: A -> B, C -> D
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");
        graph.addEdge("A", "B", 1);
        graph.addEdge("C", "D", 1);

        boolean[] visited = new boolean[graph.numVertices()];
        boolean[] recursionStack = new boolean[graph.numVertices()];

        assertFalse(Algorithms.detectCycleDFS(graph, "A", visited, recursionStack),
                "Should not detect a cycle in a disconnected graph.");
    }

    @Test
    void testDetectCycleDFS_SelfLoop() {
        // Grafo com um ciclo simples de auto-loop: A -> A
        graph.addVertex("A");
        graph.addEdge("A", "A", 1);

        boolean[] visited = new boolean[graph.numVertices()];
        boolean[] recursionStack = new boolean[graph.numVertices()];

        assertTrue(Algorithms.detectCycleDFS(graph, "A", visited, recursionStack),
                "Should detect a self-loop (A -> A).");
    }

    @Test
    void testHasCircularDependency_SimpleCycle() {
        // Grafo com um ciclo simples: A -> B -> A
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "A", 1);

        assertTrue(Algorithms.hasCircularDependency(graph),
                "Should detect a simple cycle (A -> B -> A).");
    }

    @Test
    void testHasCircularDependency_NoCycle() {
        // Grafo sem ciclos: A -> B -> C
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 1);

        assertFalse(Algorithms.hasCircularDependency(graph),
                "Should not detect any cycle.");
    }

    @Test
    void testHasCircularDependency_ComplexCycle() {
        // Grafo com um ciclo complexo: A -> B -> C -> A
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 1);
        graph.addEdge("C", "A", 1);

        assertTrue(Algorithms.hasCircularDependency(graph),
                "Should detect a complex cycle (A -> B -> C -> A).");
    }

    @Test
    void testHasCircularDependency_DisconnectedGraph() {
        // Grafo desconexo: A -> B, C -> D
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");
        graph.addEdge("A", "B", 1);
        graph.addEdge("C", "D", 1);

        assertFalse(Algorithms.hasCircularDependency(graph),
                "Should not detect a cycle in a disconnected graph.");
    }

    @Test
    void testHasCircularDependency_SelfLoop() {
        // Grafo com um ciclo simples de auto-loop: A -> A
        graph.addVertex("A");
        graph.addEdge("A", "A", 1);

        assertTrue(Algorithms.hasCircularDependency(graph),
                "Should detect a self-loop (A -> A).");
    }
}

