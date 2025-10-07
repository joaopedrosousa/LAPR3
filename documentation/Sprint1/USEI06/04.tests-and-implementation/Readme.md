# USEI02 - Implement a simulator

## 4. Tests 

**Test 1:** Tests the initialization of the Simulator.

	@Test
    public void testSimulatorInitialization() {
        assertNotNull(simulator);
    }
	

**Test 2:** Tests the runSimulation method of the Simulator.

	@Test
    public void testRunSimulation() {
        boolean success = simulator.runSimulation();

        assertTrue(success);
        Article article1 = articles.get(0);
        assertFalse(article1.hasMoreOperations());

        Article article2 = articles.get(1);
        assertFalse(article2.hasMoreOperations());
    }

**Test 3:** Tests the movement of articles between operations

    @Test
    public void testArticleMovementBetweenOperations() {
        simulator.runSimulation();

        Article article1 = articles.get(0);
        Article article2 = articles.get(1);

        assertFalse(article1.hasMoreOperations());
        assertFalse(article2.hasMoreOperations());
    }

**Test 4:** Tests that all queues are empty after processing

    @Test
    public void testAllQueuesEmptyAfterProcessing() {
        simulator.runSimulation();

        assertTrue(simulator.areAllQueuesEmpty());
    }

**Test 5:** Tests the behavior of the Simulator when there are no articles to process.

    @Test
    public void testNoArticlesToProcess() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Simulator(new ArrayList<>(), workStations, priority);
        });
    }

**Test 6:** Tests the behavior of the Simulator when there are no workstations available.
    
    @Test
    public void testNoWorkStationsAvailable() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Simulator(articles, new ArrayList<>(), priority);
        });
    }

**Test 7:** Tests the behavior of the Simulator when workstations are busy.
    
    @Test
    public void testQueueWhenStationsAreBusy() {
        articles.add(new Article(3, Priority.NORMAL, List.of("CUT")));
        articles.add(new Article(4, Priority.NORMAL, List.of("CUT")));
        simulator = new Simulator(articles, workStations, priority);

        simulator.runSimulation();
        assertTrue(simulator.areAllQueuesEmpty());

        for (Article article : articles) {
            assertFalse(article.hasMoreOperations());
        }
    }

**Test 8:** Tests the status of all queues after running the simulation.

    @Test
    public void testAreAllQueuesEmptyDuringSimulation() {
        simulator.runSimulation();

        assertTrue(simulator.areAllQueuesEmpty());
        for (Article article : articles) {
            assertFalse(article.hasMoreOperations());
        }
    }
**Test 9:** Test tha method getFlowDependencies.
   
      @Test
      public void testGetFlowDependencies() {
         simulator.runSimulation();

        Map<String, List<Entry<String, Integer>>> flowDependencies = simulator.getFlowDependencies();
        assertNotNull(flowDependencies);

        assertTrue(flowDependencies.containsKey("WS1"));
        List<Entry<String, Integer>> ws1Transitions = flowDependencies.get("WS1");

        boolean transitionFound = ws1Transitions.stream()
                .anyMatch(entry -> entry.getKey().equals("WS2") && entry.getValue() > 0);

        assertTrue(transitionFound);

        assertTrue(flowDependencies.containsKey("WS3"));
        List<Entry<String, Integer>> ws3Transitions = flowDependencies.get("WS3");

        transitionFound = ws3Transitions.stream()
                .anyMatch(entry -> entry.getKey().equals("WS2") && entry.getValue() > 0);

        assertTrue(transitionFound);
    }

## 5. Construction (Implementation)

### Class runSimulation()

```java
public boolean runSimulation() {
    boolean itemsProcessed;
    boolean simulationSuccessful = true;

    try {
        do {
            itemsProcessed = false;
            List<Article> articlesToMove = new ArrayList<>();

            for (String operation : new HashSet<>(operationQueues.keySet())) {
                Queue<Article> queue = operationQueues.get(operation);

                if (queue == null) {
                    throw new IllegalArgumentException("Operation queue '" + operation + "' was not initialized.");
                }

                if (!queue.isEmpty()) {
                    List<Article> sortedQueue = new ArrayList<>(queue);
                    if (usePriority) {
                        // Sort articles by priority if usePriority is true
                        sortedQueue.sort(Comparator.comparing(Article::getPriority).reversed());
                    }

                    List<WorkStation> stations = operationWorkStations.get(operation);

                    if (stations == null || stations.isEmpty()) {
                        throw new IllegalStateException("No workstations available for operation: " + operation);
                    }

                    for (WorkStation ws : stations) {
                        if (!sortedQueue.isEmpty() && ws.isAvailable(globalTime)) {
                            Article article = sortedQueue.remove(0);
                            queue.remove(article);

                            // Calculate waiting time and update stats
                            int waitingTime = globalTime - article.getArrivalTime();
                            addWaitingTime(operation, waitingTime);

                            // Process the article at the workstation
                            ws.processArticle(article, globalTime);
                            String message = "Processing article " + article.getId() + " on workstation " + ws.getWorkstationID() +
                                    " for operation " + operation + " at time " + globalTime + ", taking " + ws.getProcessingTime() + " units of time.";
                            simulationLog.append(message).append("\n");

                            itemsProcessed = true;

                            // Track execution time
                            addExecutionTime(operation, ws.getProcessingTime());

                            // Move article to the next operation
                            String currentStation = ws.getWorkstationID();
                            article.moveToNextOperation();
                            String nextOperation = article.getNextOperation();

                            if (nextOperation != null) {
                                articlesToMove.add(article);
                                article.setArrivalTime(globalTime);
                                String moveMessage = "Article " + article.getId() + " is being moved to the next operation: " + nextOperation;
                                simulationLog.append(moveMessage).append("\n");

                                // Update flow dependencies between workstations
                                List<WorkStation> nextStations = operationWorkStations.get(nextOperation);
                                if (nextStations != null && !nextStations.isEmpty()) {
                                    String nextStation = nextStations.getFirst().getWorkstationID();
                                    updateFlowDependencies(currentStation, nextStation);
                                }
                            } else {
                                simulationLog.append("Article " + article.getId() + " has completed all operations.\n");
                            }
                        }
                    }
                }
            }

            // Move articles to the next operation's queue
            for (Article article : articlesToMove) {
                String nextOperation = article.getNextOperation();
                if (nextOperation != null) {
                    operationQueues.computeIfAbsent(nextOperation, k -> new LinkedList<>()).add(article);
                }
            }

            globalTime++;

        } while (itemsProcessed || !areAllQueuesEmpty());

    } catch (Exception e) {
        simulationSuccessful = false;
    }

    return simulationSuccessful;
}

private void addExecutionTime(String operation, int executionTime) {
    executionTimesPerOperation.computeIfAbsent(operation, k -> new ArrayList<>()).add(executionTime);
}

private void updateFlowDependencies(String currentStation, String nextStation) {
   Map<String, Integer> transitions = flowDependencies.computeIfAbsent(currentStation, k -> new HashMap<>());
   transitions.put(nextStation, transitions.getOrDefault(nextStation, 0) + 1);
}

public Map<String, List<Entry<String, Integer>>> getFlowDependencies() {
   Map<String, List<Entry<String, Integer>>> sortedDependencies = new HashMap<>();

   for (String station : flowDependencies.keySet()) {
      Map<String, Integer> transitions = flowDependencies.get(station);

      List<Entry<String, Integer>> sortedTransitions = transitions.entrySet().stream()
              .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
              .collect(Collectors.toList());

      sortedDependencies.put(station, sortedTransitions);
   }

   return sortedDependencies;
}


```

## 6. Integration and Demo 

* A new option on the Collaborator menu options was added.


## 7. Observations

Method: updateFlowDependencies()

This method updates the transition map between stations.

1. Accessing or creating the transition map:
- The computeIfAbsent operation fetches or creates a new transition map for a station, with complexity O(1).

2. Updating the transition counter:
- The getOrDefault operation gets the current value of a transition (or 0 if it doesn't exist), and the put operation updates the value in the map. Both have complexity O(1).

Total complexity: O(1)