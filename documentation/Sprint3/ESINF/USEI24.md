```java
package pt.ipp.isep.dei.lapr3.project.ui.console;

import pt.ipp.isep.dei.lapr3.project.controller.GraphController;
import pt.ipp.isep.dei.lapr3.project.domain.Activity;
import pt.ipp.isep.dei.lapr3.project.domain.graph.map.MapGraph;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * The type Simulate project delays ui.
 */
public class SimulateProjectDelaysUI implements Runnable {
    private final GraphController graphController; // Controlador para interagir com os dados do grafo
    private List<Activity> activities; // Lista de atividades disponíveis

    /**
     * Instantiates a new Simulate project delays ui.
     *
     * @param graphController the graph controller
     */
    public SimulateProjectDelaysUI(GraphController graphController) {
        this.graphController = graphController; // \(O(1)\)
    }

    /**
     * Instantiates a new Simulate project delays ui for testing purposes.
     *
     * @param graphController the graph controller
     * @param activities      the activities
     */
    public SimulateProjectDelaysUI(GraphController graphController, List<Activity> activities) {
        this.graphController = graphController; // \(O(1)\)
        this.activities = activities;          // \(O(1)\)
    }

    @Override
    public void run() {
        if (graphController != null) { // Verificação simples \(O(1)\)
            activities = graphController.getActivities(); // Recupera atividades \(O(n)\), onde \(n\) é o número total de atividades
            promptAndUpdateActivityDuration(graphController.getGraph()); // Executa interação com o usuário \(O(m)\), onde \(m\) é o número de arestas
        }
    }

    /**
     * Prompt and update activity duration.
     *
     * @param graph the graph
     */
    public void promptAndUpdateActivityDuration(MapGraph<Activity, Double> graph) {
        Scanner scanner = new Scanner(System.in); // Inicializa o scanner para entrada do usuário \(O(1)\)

        // Obter a atividade válida escolhida pelo usuário
        Activity targetActivity = getValidActivity(graph, scanner); // \(O(n)\), onde \(n\) é o número de vértices do grafo

        // Solicitar nova duração válida ao usuário
        double newDuration = getValidDuration(scanner, targetActivity); // \(O(1)\), assumindo entrada válida como constante

        // Atualizar a duração da atividade selecionada
        updateActivityDuration(targetActivity, newDuration); // Atualização direta \(O(1)\)
    }

    /**
     * Gets valid activity.
     *
     * @param graph   the graph
     * @param scanner the scanner
     * @return the valid activity
     */
    public Activity getValidActivity(MapGraph<Activity, Double> graph, Scanner scanner) {
        Activity targetActivity = null;

        // Exibe atividades disponíveis para o usuário
        showActivities(); // Itera por todas as atividades \(O(n)\)

        while (targetActivity == null) { // Laço até que o utilizador insira uma ID válida
            System.out.print("Enter the ID of the activity you want to update: ");
            String activityId = scanner.nextLine(); // Leitura de entrada do usuário \(O(1)\)

            // Procura pela atividade no grafo \(O(n)\)
            for (Activity activity : graph.vertices()) { // Iteração \(O(n)\)
                if (activity.getId().equals(activityId)) { // Comparação de strings \(O(1)\) por iteração
                    targetActivity = activity; // Atribuição se encontrar a atividade \(O(1)\)
                    break;
                }
            }

            if (targetActivity == null) { // Mensagem de erro se a ID não for válida \(O(1)\)
                System.out.println("Invalid ID. Please enter a valid activity ID.");
            }
        }

        return targetActivity; // Retorna a atividade válida encontrada \(O(1)\)
    }

    /**
     * Gets valid duration.
     *
     * @param scanner  the scanner
     * @param activity the activity
     * @return the valid duration
     */
    public double getValidDuration(Scanner scanner, Activity activity) {
        double newDuration = -1;

        while (newDuration < 0) { // Laço até que o utilizador insira uma duração válida \(O(1)\) no pior caso, considerando entrada única
            System.out.print("Enter the new duration for activity " + activity.getId() + ": ");
            try {
                newDuration = Double.parseDouble(scanner.nextLine()); // Conversão de string para double \(O(1)\)
                if (newDuration < 0) { // Validação de número negativo \(O(1)\)
                    System.out.println("Duration cannot be negative. Please try again.");
                }
            } catch (NumberFormatException e) { // Tratamento de entrada inválida \(O(1)\)
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }

        return newDuration; // Retorna a nova duração válida \(O(1)\)
    }

    /**
     * Update activity duration.
     *
     * @param activity    the activity
     * @param newDuration the new duration
     */
    public void updateActivityDuration(Activity activity, double newDuration) {
        activity.setDuration(newDuration); // Atualiza a duração da atividade diretamente \(O(1)\)
        System.out.println("Duration of activity " + activity.getId() + " updated to " + newDuration); // Mensagem ao usuário \(O(1)\)
    }

    private void showActivities() {
        // Exibe o cabeçalho formatado \(O(1)\)
        System.out.println("\n╔═════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                 Choose the activity to delay                                ║");
        System.out.println("╠═════════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.printf("║ %-10s │ %-55s │ %-20s ║%n", "ID", "Description", "Current Duration");
        System.out.println("╠════════════╪═════════════════════════════════════════════════════════╪══════════════════════╣");

        // Itera por todas as atividades para exibir seus dados \(O(n)\)
        for (Activity activity : activities) {
            System.out.printf("║ %-10s │ %-55s │ %-20.2f ║%n",
                    activity.getId(),
                    activity.getDescription(),
                    activity.getDuration());
        }

        // Exibe o rodapé formatado \(O(1)\)
        System.out.println("╚═════════════════════════════════════════════════════════════════════════════════════════════╝");
    }
}

```