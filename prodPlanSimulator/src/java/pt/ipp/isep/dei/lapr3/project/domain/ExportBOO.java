package pt.ipp.isep.dei.lapr3.project.domain;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * The type Production tree graphviz exporter.
 */
public class ExportBOO {

    private final ProductionTree productionTree;

    /**
     * Instantiates a new Production tree graphviz exporter.
     *
     * @param productionTree the production tree
     */
    public ExportBOO(ProductionTree productionTree) {
        this.productionTree = productionTree;
    }

    /**
     * Generates the Graphviz DOT representation of the production tree.
     *
     * @return A string representing the tree in DOT format.
     */
    public String generateDotRepresentation() {
        StringBuilder dotBuilder = new StringBuilder();

        dotBuilder.append("digraph ProductionTree {\n");
        dotBuilder.append("  node [shape=box];\n");

        for (ProductionNode node : productionTree.getNodesOfTree()) {
            // Add node details
            dotBuilder.append(String.format("  node%d [label=\"Operation: %s\\nItem: %s\"];\n",
                    node.getOperationID(),
                    safeString(productionTree.getOpDescripion(node.getOperationID())),
                    safeString(productionTree.getItemName(node.getItemID())),
                    node.getItemQuantity()));

            // Add edges to child operations
            for (Integer operationId : node.getOperationMap().keySet()) {
                dotBuilder.append(String.format("  node%d -> node%d [label=\"%.2f\"];\n",
                        node.getOperationID(),
                        operationId,
                        node.getOperationMap().get(operationId)));
            }

            // Add edges to materials
            for (Integer materialId : node.getMaterialMap().keySet()) {
                String materialName = safeString(productionTree.getItemName(materialId));
                dotBuilder.append(String.format("  node%d -> mat%d [label=\"%.2f\"];\n",
                        node.getOperationID(),
                        materialId,
                        node.getMaterialMap().get(materialId)));
                dotBuilder.append(String.format("  mat%d [label=\"Material: %s\", shape=ellipse, style=dotted];\n",
                        materialId, materialName));
            }
        }

        dotBuilder.append("}\n");
        return dotBuilder.toString();
    }

    /**
     * Exports the DOT content to a file and optionally renders the graph.
     *
     * @param outputDotPath   Path to save the DOT file.
     * @param outputImagePath Path to save the rendered graph (if null, skips rendering).
     * @throws IOException If an error occurs during file operations.
     */
    public void exportToFile(String outputDotPath, String outputImagePath) throws IOException {
        // Write the DOT content to a file
        String dotContent = generateDotRepresentation();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputDotPath))) {
            writer.write(dotContent);
        }

        // If an output image path is provided, render the graph using Graphviz
        if (outputImagePath != null) {
            ProcessBuilder processBuilder = new ProcessBuilder(
                    "dot", "-Tpng", outputDotPath, "-o", outputImagePath
            );
            try {
                Process process = processBuilder.start();
                process.waitFor();
                if (process.exitValue() != 0) {
                    throw new RuntimeException("Error rendering graph. Ensure Graphviz is installed.");
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Graph rendering was interrupted.");
            }
        }
    }

    /**
     * Ensures the string is safe for DOT format.
     *
     * @param input Input string.
     * @return Escaped string for DOT compatibility.
     */
    private String safeString(String input) {
        return input == null ? "" : input.replace("\"", "\\\"");
    }
}
