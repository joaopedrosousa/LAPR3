package pt.ipp.isep.dei.lapr3.project.domain.graph.map;

import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.lapr3.project.domain.graph.Edge;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for {@link MapVertex}.
 */
public class MapVertexTest {

    /**
     * Tests the constructor and {@link MapVertex#getElement()} method.
     * Verifies the correct element assignment and null element exception.
     */
    @Test
    void testConstructorAndGetElement() {
        MapVertex<String, Integer> vertex = new MapVertex<>("A");
        assertEquals("A", vertex.getElement(), "Vertex element should be 'A'");

        assertThrows(RuntimeException.class, () -> new MapVertex<>(null), "Constructor should throw an exception if the element is null");
    }

    /**
     * Tests the {@link MapVertex#addAdjVert(Object, Edge)} and {@link MapVertex#getEdge(Object)} methods.
     * Verifies that an edge can be added and retrieved correctly.
     */
    @Test
    void testAddAdjVertAndGetEdge() {
        MapVertex<String, Integer> vertex = new MapVertex<>("A");
        Edge<String, Integer> edge = new Edge<>("A", "B", 5);

        vertex.addAdjVert("B", edge);

        assertNotNull(vertex.getEdge("B"), "Edge to 'B' should exist");
        assertEquals(edge, vertex.getEdge("B"), "Edge to 'B' should be the same as the one added");
    }

    /**
     * Tests the {@link MapVertex#remAdjVert(Object)} method.
     * Verifies that an adjacent vertex can be removed and the edge is deleted.
     */
    @Test
    void testRemAdjVert() {
        MapVertex<String, Integer> vertex = new MapVertex<>("A");
        Edge<String, Integer> edge = new Edge<>("A", "B", 5);

        vertex.addAdjVert("B", edge);
        assertEquals(1, vertex.numAdjVerts(), "Vertex should have one adjacent vertex");

        vertex.remAdjVert("B");
        assertNull(vertex.getEdge("B"), "Edge to 'B' should be removed");
        assertEquals(0, vertex.numAdjVerts(), "Vertex should have no adjacent vertices");
    }

    /**
     * Tests the {@link MapVertex#numAdjVerts()} method.
     * Verifies the number of adjacent vertices.
     */
    @Test
    void testNumAdjVerts() {
        MapVertex<String, Integer> vertex = new MapVertex<>("A");
        assertEquals(0, vertex.numAdjVerts(), "Vertex should start with no adjacent vertices");

        vertex.addAdjVert("B", new Edge<>("A", "B", 5));
        vertex.addAdjVert("C", new Edge<>("A", "C", 10));

        assertEquals(2, vertex.numAdjVerts(), "Vertex should have two adjacent vertices");
    }

    /**
     * Tests the {@link MapVertex#getAllAdjVerts()} method.
     * Verifies the retrieval of all adjacent vertices.
     */
    @Test
    void testGetAllAdjVerts() {
        MapVertex<String, Integer> vertex = new MapVertex<>("A");
        vertex.addAdjVert("B", new Edge<>("A", "B", 5));
        vertex.addAdjVert("C", new Edge<>("A", "C", 10));

        Collection<String> adjVerts = vertex.getAllAdjVerts();
        assertTrue(adjVerts.contains("B"), "Adjacent vertices should contain 'B'");
        assertTrue(adjVerts.contains("C"), "Adjacent vertices should contain 'C'");
        assertEquals(2, adjVerts.size(), "There should be two adjacent vertices");
    }

    /**
     * Tests the {@link MapVertex#getAllOutEdges()} method.
     * Verifies the retrieval of all outgoing edges.
     */
    @Test
    void testGetAllOutEdges() {
        MapVertex<String, Integer> vertex = new MapVertex<>("A");
        Edge<String, Integer> edge1 = new Edge<>("A", "B", 5);
        Edge<String, Integer> edge2 = new Edge<>("A", "C", 10);

        vertex.addAdjVert("B", edge1);
        vertex.addAdjVert("C", edge2);

        Collection<Edge<String, Integer>> outEdges = vertex.getAllOutEdges();
        assertTrue(outEdges.contains(edge1), "Outgoing edges should contain edge to 'B'");
        assertTrue(outEdges.contains(edge2), "Outgoing edges should contain edge to 'C'");
        assertEquals(2, outEdges.size(), "There should be two outgoing edges");
    }

    /**
     * Tests the {@link MapVertex#toString()} method.
     * Verifies the string representation of the vertex and its edges.
     */
    @Test
    void testToString() {
        MapVertex<String, Integer> vertex = new MapVertex<>("A");
        Edge<String, Integer> edge1 = new Edge<>("A", "B", 5);
        Edge<String, Integer> edge2 = new Edge<>("A", "C", 10);

        vertex.addAdjVert("B", edge1);
        vertex.addAdjVert("C", edge2);

        String toString = vertex.toString();

        assertTrue(toString.startsWith("A: \n"), "String representation should start with the vertex element followed by ': '");
        assertTrue(toString.contains("  -> B [Weight: 5]\n"), "String representation should include edge to 'B' with weight 5");
        assertTrue(toString.contains("  -> C [Weight: 10]\n"), "String representation should include edge to 'C' with weight 10");
    }
}
