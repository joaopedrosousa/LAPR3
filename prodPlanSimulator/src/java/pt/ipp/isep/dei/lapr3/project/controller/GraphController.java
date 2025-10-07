package pt.ipp.isep.dei.lapr3.project.controller;

import pt.ipp.isep.dei.lapr3.project.domain.*;
import pt.ipp.isep.dei.lapr3.project.domain.graph.Edge;
import pt.ipp.isep.dei.lapr3.project.domain.graph.Graph;
import pt.ipp.isep.dei.lapr3.project.domain.graph.Algorithms;
import pt.ipp.isep.dei.lapr3.project.domain.graph.map.MapGraph;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;


/**
 * The type Graph controller.
 */
public class GraphController {
    private List<Activity> activities = new ArrayList<>();
    private ProjectScheduler projectScheduler;
    private ExportProjectSchedule exporter;
    private MapGraph<Activity, Double> graph;

    /**
     * Instantiates a new Graph controller.
     */
    public GraphController() {
        this.graph = new MapGraph<>(true);
    }

    /**
     * Sets graph.
     *
     * @param filePath the file path
     */
    public void setupGraph(String filePath) {
        CSVLoader loader = new CSVLoader();

        loader.mapActivities(filePath);

        activities = loader.getActivities();
        projectScheduler = new ProjectScheduler(activities);
        exporter = new ExportProjectSchedule();

    }

    /**
     * Sets graph with a specific list of activities, for testing purposes.
     *
     * @param activitiesForTesting the activities for testing
     */
    public void setupGraph(List<Activity> activitiesForTesting) {
        activities = activitiesForTesting;
        projectScheduler = new ProjectScheduler(activities);
        exporter = new ExportProjectSchedule();
    }


    /**
     * Build graph map graph.
     *
     * @return the map graph
     */
    public MapGraph<Activity, Double> buildGraph() {
        Map<String, Activity> activityMap = new HashMap<>();
        List<Activity> startActivities = new ArrayList<>();
        Set<Activity> endActivities = new HashSet<>();

        Activity superStart = new Activity("Start", "Start", 0.0, "none", 0.0, new ArrayList<>());
        activities.add(superStart);
        graph.addVertex(superStart);

        Activity superEnd = new Activity("End", "End", 0.0, "none", 0.0, new ArrayList<>());
        activities.add(superEnd);

        for (Activity activity : activities) {
            activityMap.put(activity.getId(), activity);
            graph.addVertex(activity);

            if (activity.getPredecessors().isEmpty() && !activity.equals(superStart) && !activity.equals(superEnd)) {
                startActivities.add(activity);
            }
        }

        for (Activity activity : activities) {
            for (String idPred : activity.getPredecessors()) {
                Activity predAct = activityMap.get(idPred);
                if (predAct != null && !predAct.equals(activity)) {
                    graph.addEdge(predAct, activity, predAct.getDuration());
                }
            }
        }

        for (Activity activity : activities) {
            boolean hasSuccessor = false;
            for (Edge<Activity, Double> edge : graph.outgoingEdges(activity)) {
                if (edge.getVDest() != null) {
                    hasSuccessor = true;
                    break;
                }
            }
            if (!hasSuccessor && !activity.equals(superStart) && !activity.equals(superEnd)) {
                endActivities.add(activity);
            }
        }

        for (Activity startActivity : startActivities) {
            graph.addEdge(superStart, startActivity, 0.0);
        }

        for (Activity endActivity : endActivities) {
            graph.addEdge(endActivity, superEnd, 0.0);
        }

        return graph;
    }


    /**
     * Gets graph.
     *
     * @return the graph
     */
    public MapGraph<Activity, Double> getGraph() {
        return graph;
    }

    /**
     * Has circular dependency boolean.
     *
     * @param graph the graph
     * @return the boolean
     */
    public boolean hasCircularDependency(Graph<Activity, Double> graph) {
        return Algorithms.hasCircularDependency(graph);
    }


    /**
     * Chama o método calculateTimes do ProjectScheduler para calcular os tempos.
     */
    public void calculateTimes() {
        projectScheduler.calculateTimes();
        projectScheduler.displayTimes();
    }

    /**
     * Chama o método identifyCriticalPath do ProjectScheduler para identificar o caminho crítico.
     */
    public void identifyCriticalPath() {
        if (projectScheduler == null || activities.isEmpty()) {
            System.out.println("Error: ProjectScheduler is not initialized or no activities available.");
            return;
        }
        projectScheduler.identifyCriticalPath();
    }


    /**
     * Exporta o cronograma de atividades para um arquivo CSV.
     * O cronograma inclui o nome da atividade, início, término e duração.
     *
     * @param filename o nome do arquivo para salvar o cronograma
     * @throws IOException se ocorrer um erro ao escrever o arquivo
     */
    public void exportSchedule(String filename) throws IOException {
        exporter.exportScheduleToCSV(projectScheduler, "schedule.csv");
    }

    /**
     * Identifica os gargalos de atividades e exibe a análise.
     * Chama os métodos da classe Bottlenecks para realizar a identificação dos gargalos.
     */
    public void analyzeBottlenecks() {
        List<Map<String, Object>> bottlenecks = Bottlenecks.analyzeBottlenecks(activities);

        Bottlenecks.displayBottleneckAnalysis(bottlenecks);
    }

    /**
     * Exports the graph to a DOT file and optionally generates a graph image.
     *
     * @param outputDotPath   Path to save the DOT file.
     * @param outputImagePath Path to save the rendered image (if null, skips rendering).
     */
    public void exportGraphToDOT(String outputDotPath, String outputImagePath) {
        try {
            MapGraph<Activity, Double> graph = buildGraph();
            ExportGraph exporter = new ExportGraph();

            exporter.exportToFile(graph, outputDotPath, outputImagePath);


        } catch (IOException e) {
            System.err.println("Error exporting graph: " + e.getMessage());
        }
    }

    /**
     * Gets activities.
     *
     * @return the activities
     */
    public List<Activity> getActivities() {
        return activities;
    }

    /**
     * Performs topological sorting of the activities.
     *
     * @return a list of activities in topological order
     * @throws IllegalStateException if the graph has cycles
     */
    public List<Activity> performTopologicalSort() {
        ActivityTopologicalSort topologicalSorter = new ActivityTopologicalSort();
        return topologicalSorter.performTopologicalSort(activities);
    }

    /**
     * Resets the graph.
     */
    public void resetGraph() {
        this.graph = new MapGraph<>(true);
    }
}

