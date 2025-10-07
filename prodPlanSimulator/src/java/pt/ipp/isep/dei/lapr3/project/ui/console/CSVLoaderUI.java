package pt.ipp.isep.dei.lapr3.project.ui.console;

import pt.ipp.isep.dei.lapr3.project.controller.CSVLoaderController;


/**
 * The type Csv loader ui.
 */
public class CSVLoaderUI implements Runnable {
    private final CSVLoaderController controller;

    /**
     * Instantiates a new Csv loader ui.
     */
    public CSVLoaderUI () {
        controller = new CSVLoaderController();
    }


    public void run() {
        System.out.println("\n---Reading Files!---");

            controller.readFilesSimulator();
            controller.readFilesTree();

    }
}