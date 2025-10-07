package pt.ipp.isep.dei.lapr3.project.domain;

import pt.ipp.isep.dei.lapr3.project.domain.graph.Edge;
import pt.ipp.isep.dei.lapr3.project.domain.graph.map.MapGraph;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * The type Export graph.
 */
public class ExportGraph {

    /**
     * Gera a representação DOT do grafo.
     *
     * @param graph Grafo a ser exportado.
     * @return String contendo a representação DOT do grafo.
     */
    private String generateDotContent(MapGraph<Activity, Double> graph) {
        StringBuilder dotBuilder = new StringBuilder();
        dotBuilder.append("digraph G {\n");

        for (Activity vertex : graph.vertices()) {
            for (Edge<Activity, Double> edge : graph.outgoingEdges(vertex)) {
                dotBuilder.append(String.format(
                        "  \"%s\" -> \"%s\" [label=\"%.2f\"];\n",
                        edge.getVOrig().getId(),
                        edge.getVDest().getId(),
                        edge.getWeight()
                ));
            }
        }

        dotBuilder.append("}");
        return dotBuilder.toString();
    }

    /**
     * Exporta o grafo no formato DOT para um arquivo.
     *
     * @param graph    Grafo a ser exportado.
     * @param fileName Nome do arquivo DOT de saída.
     * @throws IOException Se ocorrer um erro ao escrever o arquivo.
     */
    public void exportGraphToDOT(MapGraph<Activity, Double> graph, String fileName) throws IOException {
        String dotContent = generateDotContent(graph);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(dotContent);
            System.out.println("DOT file created: " + fileName);
        }
    }

    /**
     * Exporta o grafo em formato DOT e, opcionalmente, gera uma imagem usando o Graphviz.
     *
     * @param graph           Grafo a ser exportado.
     * @param outputDotPath   Caminho do arquivo DOT.
     * @param outputImagePath Caminho do arquivo de imagem (se null, a imagem não é gerada).
     * @throws IOException Se ocorrer um erro durante a exportação ou geração da imagem.
     */
    public void exportToFile(MapGraph<Activity, Double> graph, String outputDotPath, String outputImagePath) throws IOException {
        // Exporta o DOT
        exportGraphToDOT(graph, outputDotPath);

        // Gera a imagem com o Graphviz, se necessário
        if (outputImagePath != null) {
            ProcessBuilder processBuilder = new ProcessBuilder(
                    "dot", "-Tpng", outputDotPath, "-o", outputImagePath
            );

            try {
                Process process = processBuilder.start();
                int exitCode = process.waitFor();

                if (exitCode == 0) {
                    System.out.println("Graph image created: " + outputImagePath);
                } else {
                    throw new RuntimeException("Error rendering graph. Ensure Graphviz is installed and in PATH.");
                }
            } catch (IOException e) {
                throw new IOException("Error during Graphviz execution: " + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Graph rendering was interrupted.");
            }
        }
    }
}
