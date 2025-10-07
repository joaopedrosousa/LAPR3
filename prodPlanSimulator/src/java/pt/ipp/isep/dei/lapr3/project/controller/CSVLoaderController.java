package pt.ipp.isep.dei.lapr3.project.controller;

import pt.ipp.isep.dei.lapr3.project.domain.CSVLoader;

/**
 * The type Csv loader controller.
 */
public class CSVLoaderController {

    /**
     * Read the simulator files.
     */
    public void readFilesSimulator() {
        CSVLoader loader = new CSVLoader();
        loader.mapWorkstations("data.csv\\workstations.csv");
        loader.mapArticles("data.csv\\articles.csv");

        if (loader.getArticles().isEmpty() || loader.getWorkstations().isEmpty()) {
            System.out.println("No data was loaded.");
        } else {
            System.out.println("Data loaded successfully.");
        }
    }

    /**
     * Read the tree files
     */
    public void readFilesTree() {
        CSVLoader loader = new CSVLoader();
        loader.mapItems("items.csv");
        loader.mapBOO("boo_v2.csv");
        loader.mapOperations("operations.csv");

        if (loader.getItems().isEmpty() || loader.getBOOData().isEmpty() || loader.getOperations().isEmpty()) {
            System.out.println("No data was loaded.");
        } else {
            System.out.println("Data loaded successfully.");
        }
    }
}