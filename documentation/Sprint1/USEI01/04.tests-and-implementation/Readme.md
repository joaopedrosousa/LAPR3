# USEI02 - Implement a simulator

## 4. Tests 

**Test 1:** est the mapping of articles from a CSV file.
Verifies that articles are loaded correctly into the list, including their ID, priority, and operations.

	@Test
    public void testMapArticles() throws IOException {
        String csvContent = "ItemId;Priority;Operation1;Operation2\n" +
                "1;HIGH;OperationA;OperationB\n" +
                "2;NORMAL;OperationC\n" +
                "3;LOW;OperationD;OperationE;OperationF";

        File tempFile = createTempFile("articles", csvContent);
        csvLoader.mapArticles(tempFile.getAbsolutePath());

        List<Article> articles = csvLoader.getArticles();
        Assertions.assertEquals(3, articles.size());

        Article article1 = articles.get(0);
        Assertions.assertEquals(1, article1.getId());
        Assertions.assertEquals(Priority.HIGH, article1.getPriority());
        Assertions.assertEquals(List.of("OperationA", "OperationB"), article1.getOperations());

        Article article2 = articles.get(1);
        Assertions.assertEquals(2, article2.getId());
        Assertions.assertEquals(Priority.NORMAL, article2.getPriority());
        Assertions.assertEquals(List.of("OperationC"), article2.getOperations());

        Article article3 = articles.get(2);
        Assertions.assertEquals(3, article3.getId());
        Assertions.assertEquals(Priority.LOW, article3.getPriority());
        Assertions.assertEquals(List.of("OperationD", "OperationE", "OperationF"), article3.getOperations());
    }



**Test 2:** Test the mapping of workstations from a CSV file.
Verifies that workstations are loaded correctly into the list, including their ID, operation name, and processing time.

	@Test
    public void testMapWorkstations() throws IOException {
        String csvContent = "WorkstationId;OperationName;Time\n" +
                "WS1;OperationA;10\n" +
                "WS2;OperationB;20\n" +
                "WS3;OperationC;30";

        File tempFile = createTempFile("workstations", csvContent);
        csvLoader.mapWorkstations(tempFile.getAbsolutePath());

        List<WorkStation> workstations = csvLoader.getWorkstations();
        Assertions.assertEquals(3, workstations.size());

        WorkStation ws1 = workstations.get(0);
        Assertions.assertEquals("WS1", ws1.getWorkstationID());
        Assertions.assertEquals("OperationA", ws1.getOperation());
        Assertions.assertEquals(10, ws1.getProcessingTime());

        WorkStation ws2 = workstations.get(1);
        Assertions.assertEquals("WS2", ws2.getWorkstationID());
        Assertions.assertEquals("OperationB", ws2.getOperation());
        Assertions.assertEquals(20, ws2.getProcessingTime());

        WorkStation ws3 = workstations.get(2);
        Assertions.assertEquals("WS3", ws3.getWorkstationID());
        Assertions.assertEquals("OperationC", ws3.getOperation());
        Assertions.assertEquals(30, ws3.getProcessingTime());
    }

**Test 3:** Test the operations handling within the Article class.
Verifies that operations can be retrieved and advanced correctly through the Article's operation list.

    @Test
    public void testArticleOperations() {
        Article article = new Article(1, Priority.HIGH, List.of("OperationA", "OperationB", "OperationC"));

        // Check initial state
        Assertions.assertEquals(1, article.getId());
        Assertions.assertEquals(Priority.HIGH, article.getPriority());
        Assertions.assertTrue(article.hasMoreOperations());
        Assertions.assertEquals("OperationA", article.getNextOperation());

        // Move to next operation
        article.moveToNextOperation();
        Assertions.assertEquals("OperationB", article.getNextOperation());

        // Move to next operation again
        article.moveToNextOperation();
        Assertions.assertEquals("OperationC", article.getNextOperation());

        // Move to last operation
        article.moveToNextOperation();
        Assertions.assertFalse(article.hasMoreOperations());
        Assertions.assertNull(article.getNextOperation());
    }

**Test 4:**Test the operations handling within the Article class.
Verifies that operations can be retrieved and advanced correctly through the Article's operation list.

    @Test
    public void testArticleOperations() {
        Article article = new Article(1, Priority.HIGH, List.of("OperationA", "OperationB", "OperationC"));

        // Check initial state
        Assertions.assertEquals(1, article.getId());
        Assertions.assertEquals(Priority.HIGH, article.getPriority());
        Assertions.assertTrue(article.hasMoreOperations());
        Assertions.assertEquals("OperationA", article.getNextOperation());

        // Move to next operation
        article.moveToNextOperation();
        Assertions.assertEquals("OperationB", article.getNextOperation());

        // Move to next operation again
        article.moveToNextOperation();
        Assertions.assertEquals("OperationC", article.getNextOperation());

        // Move to last operation
        article.moveToNextOperation();
        Assertions.assertFalse(article.hasMoreOperations());
        Assertions.assertNull(article.getNextOperation());
    }
## 5. Construction (Implementation)

### Class CSVLoader

```java
    public class CSVLoader {
    /**
     * The Articles.
     */
    List<Article> articles = new ArrayList<>();
    /**
     * The Workstations.
     */
    List<WorkStation> workstations = new ArrayList<>();

    /**
     * Map articles.
     *
     * @param filePath the file path
     */
    public void mapArticles(String filePath) {


        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                String[] fields = line.split(";");

                int itemId = Integer.parseInt(fields[0]);
                Priority priority = Priority.valueOf(fields[1].toUpperCase());
                List<String> operations = new ArrayList<>();
                for (int i = 2; i < fields.length; i++) {
                    operations.add(fields[i]);
                }

                Article article = new Article(itemId, priority, operations);
                articles.add(article);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Map workstations.
     *
     * @param filePath the file path
     */
    public void mapWorkstations(String filePath) {

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                String[] fields = line.split(";");

                String workstationId = fields[0];
                String operationName = fields[1];
                int time = Integer.parseInt(fields[2]);

                WorkStation workstation = new WorkStation(workstationId, operationName, time);

                workstations.add(workstation);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Gets workstations.
     *
     * @return the workstations
     */
    public List<WorkStation> getWorkstations() {
        return workstations;
    }

    /**
     * Gets articles.
     *
     * @return the articles
     */
    public List<Article> getArticles() {
        return articles;
    }

}

```


## 6. Integration and Demo 




## 7. Observations

n/a