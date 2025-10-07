package pt.ipp.isep.dei.lapr3.project.domain;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;

/**
 * The type Product structure graph.
 */
public class ProductStructureGraph {

    private Map<String, ArrayList<String>> productComponents;
    private Map<String, String> componentQuantities;

    /**
     * Instantiates a new Product structure graph.
     */
    public ProductStructureGraph() {
        productComponents = new HashMap<>();
        componentQuantities = new HashMap<>();
        loadProductData("boo_v2.csv");
    }

    private void loadProductData(String csvFile) {
        String line = "";
        String csvSplitBy = ",";

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] data = line.split(csvSplitBy);
                String productName = data[1];
                String componentId = data[2];
                String componentName = data[3];
                String quantity = data[4];

                String componentLabel = componentId + " (" + componentName + ")";
                componentQuantities.put(productName + "_" + componentLabel, quantity);
                productComponents.computeIfAbsent(productName, k -> new ArrayList<>()).add(componentLabel);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Visualize product boolean.
     *
     * @param productName the product name
     * @return the boolean
     */
    public boolean visualizeProduct(String productName) {
        if (productComponents.containsKey(productName)) {
            String dotFileName = "product_structure_" + productName + ".dot";
            String imageFileName = "product_structure_" + productName + ".png";

            try {
                generateDotFile(productName, productComponents.get(productName), componentQuantities);
                generateGraphImage(dotFileName, imageFileName);
                return true;
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            }
        } else {
            return false;
        }
    }

    private void generateDotFile(String productName, ArrayList<String> components, Map<String, String> componentQuantities) throws IOException {
        StringBuilder dotGraph = new StringBuilder();
        dotGraph.append("digraph G {\n");
        dotGraph.append("rankdir=LR;\n"); // Mudado para LR para linhas retas
        dotGraph.append("node [shape=box, style=filled, color=lightgrey];\n");
        dotGraph.append("edge [arrowhead=none];\n");

        String productLabel = productName;
        dotGraph.append("\"").append(productLabel).append("\" [style=filled, fillcolor=lightblue];\n");

        // Criar nós para quantidades e componentes
        for (String component : components) {
            String quantity = componentQuantities.get(productName + "_" + component);

            // Criar um nó para a quantidade
            String quantityLabel = "Qty: " + quantity;
            dotGraph.append("\"").append(quantityLabel).append("\" [shape=ellipse, style=filled, fillcolor=lightyellow];\n");

            // Criar um nó para o componente
            dotGraph.append("\"").append(component).append("\" [shape=box, style=filled, color=lightgrey];\n");

            // Conectar o produto à quantidade e a quantidade ao componente
            dotGraph.append("\"").append(productLabel).append("\" -> \"")
                    .append(quantityLabel).append("\";\n");
            dotGraph.append("\"").append(quantityLabel).append("\" -> \"")
                    .append(component).append("\";\n");
        }

        dotGraph.append("}"); // Finalizar o gráfico

        try (FileWriter writer = new FileWriter("product_structure_" + productName + ".dot")) {
            writer.write(dotGraph.toString());
        }
    }




    private void generateGraphImage(String dotFilePath, String outputFilePath) throws IOException {
        ProcessBuilder processBuilder = new ProcessBuilder("dot", "-Tpng", dotFilePath, "-o", outputFilePath);
        processBuilder.redirectErrorStream(true);
        Process process = processBuilder.start();
        try {
            process.waitFor();
            System.out.println("The graph was generated: " + outputFilePath);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
