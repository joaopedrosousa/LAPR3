# USEI08 - Implement an improved simulator

## 4. Tests 

**Test 1:** Tests the processing of articles with priority enabled.

	@Test
    public void testPriorityProcessing() {
        priority = true;
        simulator = new Simulator(articles, workStations, priority);
        simulator.runSimulation();

        Article article1 = articles.get(0);
        assertEquals(Priority.HIGH, article1.getPriority());
        assertFalse(article1.hasMoreOperations());
    }


## 5. Integration and Demo 

* A new option on the Collaborator menu options was added.

## 6. Observations

The total complexity can be approximated as:

O(T×(O×NlogN+O×S×M))
where:

T is the total time units (i.e., number of main loop iterations),\
O is the number of operations,\
N is the average number of articles per operation queue,\
S is the average number of workstations per operation,\
M is the maximum number of articles in any operation queue.