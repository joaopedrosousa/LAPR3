package pt.ipp.isep.dei.lapr3.project.domain;

import pt.ipp.isep.dei.lapr3.project.domain.Activity;

import java.util.*;

/**
 * The type Bottlenecks.
 */
public class Bottlenecks {

    /**
     * Analyzes bottlenecks in a list of activities.
     * <p>
     * A complexidade temporal deste método é O(n²) no pior caso devido à chamada para calculatePathAppearances,
     * que pode realizar várias iterações recursivas para cada atividade.
     *
     * @param activities the list of activities
     * @return a list of maps with bottleneck metrics
     */
    public static List<Map<String, Object>> analyzeBottlenecks(List<Activity> activities) {
        if (activities == null || activities.isEmpty()) {
            throw new IllegalArgumentException("The activities list cannot be null or empty.");
        }

        Map<Activity, Integer> dependencyCounts = new HashMap<>();
        Map<Activity, Integer> pathAppearances = new HashMap<>();

        // O(n): Iteração simples sobre todas as atividades para inicializar os dados
        for (Activity activity : activities) {
            dependencyCounts.put(activity, activity.getPredecessors() == null ? 0 : activity.getPredecessors().size());
            pathAppearances.put(activity, calculatePathAppearances(activity, activities)); // O(n²) no pior caso
        }

        // O(n): Criação da lista de métricas
        List<Map<String, Object>> metricsList = new ArrayList<>();
        for (Activity activity : activities) {
            Map<String, Object> metrics = new HashMap<>();
            metrics.put("activity", activity);
            metrics.put("dependencyCount", dependencyCounts.getOrDefault(activity, 0));
            metrics.put("pathAppearances", pathAppearances.getOrDefault(activity, 0));
            metricsList.add(metrics);
        }

        // O(n log n): Ordenação das métricas pela quantidade de aparições nos caminhos (pathAppearances)
        metricsList.sort((m1, m2) -> {
            Integer appearances1 = (Integer) m1.get("pathAppearances");
            Integer appearances2 = (Integer) m2.get("pathAppearances");
            return Integer.compare(appearances2, appearances1);
        });

        return metricsList;
    }

    /**
     * Displays the bottleneck analysis in a formatted table, sorted by ID in ascending numerical order,
     * and includes a risk evaluation based on dependencies and path appearances.
     * <p>
     * A complexidade de tempo deste método é O(n log n), devido à ordenação pelo ID das atividades.
     *
     * @param bottlenecks the list of bottleneck metrics
     */
    public static void displayBottleneckAnalysis(List<Map<String, Object>> bottlenecks) {
        if (bottlenecks == null || bottlenecks.isEmpty()) {
            System.out.println("No bottleneck data available.");
            return;
        }

        // O(n log n): Ordenação dos bottlenecks por ID numérico
        bottlenecks.sort((m1, m2) -> {
            Activity activity1 = (Activity) m1.get("activity");
            Activity activity2 = (Activity) m2.get("activity");
            return compareActivityIds(activity1.getId(), activity2.getId());
        });


        System.out.println("\n╔════════╦════════════════════════════════╦═════════════════╦══════════════════════╦════════════════════╗");
        System.out.printf("║ %-6s ║ %-30s ║ %-15s ║ %-20s ║ %-18s ║%n", "ID", "Activity", "Dependencies", "Path Appearances", "Delay Risk Level");
        System.out.println("╠════════╬════════════════════════════════╬═════════════════╬══════════════════════╬════════════════════╣");

        // O(n): Percorre a lista de bottlenecks
        for (Map<String, Object> metrics : bottlenecks) {
            Activity activity = (Activity) metrics.get("activity");
            int dependencyCount = (int) metrics.get("dependencyCount");
            int pathAppearances = (int) metrics.get("pathAppearances");

            // O(1): Avaliação do nível de risco
            String riskLevel = evaluateBottleneckImpact(dependencyCount, pathAppearances);

            // O(n): Impressão dos dados
            System.out.printf("║ %-6s ║ %-30s ║ %-15d ║ %-20d ║ %-18s ║%n",
                    activity.getId(),
                    truncate(activity.getDescription(), 30),
                    dependencyCount,
                    pathAppearances,
                    riskLevel);
        }

        // O(1): Impressão do rodapé da tabela
        System.out.println("╚════════╩════════════════════════════════╩═════════════════╩══════════════════════╩════════════════════╝");
    }

    /**
     * Calculates the number of paths (sequences) that an activity appears in.
     * <p>
     * A complexidade deste método é O(n²) no pior caso devido às chamadas recursivas no método countPaths.
     *
     * @param activity   the activity to analyze
     * @param activities the list of all activities
     * @return the number of paths the activity appears in
     */
    public static int calculatePathAppearances(Activity activity, List<Activity> activities) {
        Set<Activity> visited = new HashSet<>();
        return countPaths(activity, activities, visited); // O(n²) no pior caso
    }

    /**
     * Recursively counts the paths that include the given activity.
     *
     * A complexidade deste método é O(n²) no pior caso, pois pode visitar muitas atividades num grafo.
     *
     * @param activity   the activity to analyze
     * @param activities the list of all activities
     * @param visited    a set of visited activities to avoid cycles
     * @return the number of paths the activity appears in
     */
    private static int countPaths(Activity activity, List<Activity> activities, Set<Activity> visited) {
        if (!visited.add(activity)) {
            return 0;
        }

        // O(n): Encontrar as atividades sucessoras
        long successorCount = activities.stream()
                .filter(a -> a.getPredecessors() != null && a.getPredecessors().contains(activity.getId()))
                .count();

        if (successorCount == 0) {
            visited.remove(activity);
            return 1; // End of a path
        }

        // O(n²): Contagem de caminhos recursivamente
        int pathCount = 0;
        for (Activity successor : activities) {
            if (successor.getPredecessors() != null && successor.getPredecessors().contains(activity.getId())) {
                pathCount += countPaths(successor, activities, new HashSet<>(visited));
            }
        }
        visited.remove(activity);
        return pathCount;
    }

    /**
     * Evaluates the bottleneck impact based on dependency count and path appearances.
     * <p>
     * A complexidade deste método é O(1), pois realiza apenas algumas comparações simples.
     *
     * @param dependencyCount the number of dependencies
     * @param pathAppearances the number of path appearances
     * @return the risk level as a string
     */
    public static String evaluateBottleneckImpact(int dependencyCount, int pathAppearances) {
        int totalScore = dependencyCount + pathAppearances;
        if (totalScore > 5) return "High Risk";
        if (totalScore > 2) return "Medium Risk";
        return "Low Risk";
    }

    /**
     * Truncates a text to the specified maximum length, appending "..." if truncated.
     *
     * A complexidade deste método é O(n), onde n é o tamanho da string.
     *
     * @param text      the text to truncate
     * @param maxLength the maximum length of the truncated text
     * @return the truncated text
     */
    private static String truncate(String text, int maxLength) {
        return text.length() > maxLength ? text.substring(0, maxLength - 3) + "..." : text;
    }

    /**
     * Custom comparator for alphanumeric activity IDs.
     * <p>
     * A complexidade deste método é O(1), pois realiza uma extração de número simples.
     *
     * @param id1 the first ID
     * @param id2 the second ID
     * @return the comparison result
     */
    public static int compareActivityIds(String id1, String id2) {
        int number1 = extractNumericPart(id1);
        int number2 = extractNumericPart(id2);
        return Integer.compare(number1, number2);
    }

    /**
     * Extracts the numeric part of an alphanumeric ID.
     * <p>
     * A complexidade deste método é O(n), onde n é o comprimento da string do ID.
     *
     * @param id the alphanumeric ID
     * @return the numeric part, or 0 if no number is found
     */
    static int extractNumericPart(String id) {
        String numericPart = id.replaceAll("\\D", "");
        return numericPart.isEmpty() ? 0 : Integer.parseInt(numericPart);
    }
}

/*

  Conclusão Análise de Complexidade Temporal:

    A análise da complexidade temporal revela que, embora várias operações importantes
    ocorram com complexidade O(n) ou O(n log n), o desempenho da classe é principalmente influenciado pela lógica
    recursiva de contagem de caminhos nas atividades, o que resulta numa complexidade O(n²) no pior caso.

 */
