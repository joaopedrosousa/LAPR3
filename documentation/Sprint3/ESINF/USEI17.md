```java
public MapGraph<Activity, Double> buildGraph() {
    // Mapa para associar IDs às atividades (complexidade O(1) por operação)
    Map<String, Activity> activityMap = new HashMap<>();
    // Conjuntos para registar atividades com predecessores e sucessores (O(1) por operação)
    Set<Activity> activitiesWithPredecessors = new HashSet<>();
    Set<Activity> activitiesWithSuccessors = new HashSet<>();

    // Criação dos nós fictícios "superStart" e "superEnd" (O(1))
    Activity superStart = new Activity("Start", "Start", 0.0, "none", 0.0, new ArrayList<>());
    Activity superEnd = new Activity("End", "End", 0.0, "none", 0.0, new ArrayList<>());

    // Adicionar "superStart" e "superEnd" ao grafo (O(1) cada)
    graph.addVertex(superStart); // O(1)
    graph.addVertex(superEnd);   // O(1)

    // **PASSO 1: Construir o mapa de atividades e identificar predecessores**
    for (Activity activity : activities) { // O(n), onde n é o número total de atividades
        activityMap.put(activity.getId(), activity); // O(1) por inserção no mapa
        graph.addVertex(activity);                  // O(1) por operação no grafo

        // Para cada predecessor, adiciona ao conjunto de atividades com predecessores
        for (String predId : activity.getPredecessors()) { // Iteração sobre predecessores (O(p), onde p é o número total de predecessores em todas as atividades)
            activitiesWithPredecessors.add(
                activityMap.computeIfAbsent(predId, id -> new Activity(id, "", 0.0, "", 0.0, new ArrayList<>())) // O(1)
            );
        }
    }

    // **PASSO 2: Construir as arestas no grafo**
    for (Activity activity : activities) { // O(n)
        for (String predId : activity.getPredecessors()) { // Iteração sobre predecessores (O(p))
            Activity predActivity = activityMap.get(predId); // O(1) por busca no mapa
            if (predActivity != null && !predActivity.equals(activity)) {
                graph.addEdge(predActivity, activity, predActivity.getDuration()); // O(1) por adição de aresta
                activitiesWithSuccessors.add(predActivity); // Marca como atividade com sucessor (O(1))
            }
        }
    }

    // **PASSO 3: Identificar atividades iniciais e finais**
    // Atividades iniciais: são aquelas que não estão no conjunto de predecessores
    Set<Activity> startActivities = new HashSet<>(activities); // Copiar todas as atividades (O(n))
    startActivities.removeAll(activitiesWithPredecessors);     // Diferença de conjuntos (O(n))

    // Atividades finais: são aquelas que não estão no conjunto de sucessores
    Set<Activity> endActivities = new HashSet<>(activities);   // Copiar todas as atividades (O(n))
    endActivities.removeAll(activitiesWithSuccessors);         // Diferença de conjuntos (O(n))

    // **PASSO 4: Conectar superStart e superEnd**
    // Conecta "superStart" a todas as atividades iniciais
    for (Activity startActivity : startActivities) { // O(n), no pior caso todas são atividades iniciais
        graph.addEdge(superStart, startActivity, 0.0); // O(1) por adição de aresta
    }

    // Conecta todas as atividades finais ao "superEnd"
    for (Activity endActivity : endActivities) { // O(n), no pior caso todas são atividades finais
        graph.addEdge(endActivity, superEnd, 0.0); // O(1) por adição de aresta
    }

    // Retorna o grafo finalizado
    return graph; // O(1)
}
```