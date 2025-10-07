package pt.ipp.isep.dei.lapr3.project.domain;

import pt.ipp.isep.dei.lapr3.project.ui.console.utils.Priority;

import java.io.*;
import java.util.*;

/**
 * The type Csv loader.
 */
public class CSVLoader {
    /**
     * The Articles.
     */
    List<Article> articles = new ArrayList<>(); // O(1), inicialização de lista vazia.

    /**
     * The Workstations.
     */
    List<WorkStation> workstations = new ArrayList<>(); // O(1), inicialização de lista vazia.

    /**
     * The Boo data.
     */
    List<String[]> booData = new ArrayList<>();
    /**
     * The Operations.
     */
    List<Operation> operations = new ArrayList<>();
    /**
     * The Items.
     */
    Map<Integer, Article> items = new HashMap<>();
    /**
     * The Activities.
     */
    List<Activity> activities = new ArrayList<>();

    /**
     * The Orders.
     */
    List<Order> orders = new ArrayList<>();


    /**
     * Map articles.
     *
     * @param filePath the file path
     */
    public void mapArticles(String filePath) {

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) { // O(1), inicialização do BufferedReader.
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) { // O(N), onde N é o número de linhas no ficheiro.
                if (isHeader) { // O(1), verifica se é a primeira linha.
                    isHeader = false; // O(1), atribuição.
                    continue; // O(1), pula para a próxima iteração.
                }

                String[] fields = line.split(";"); // O(M), onde M é o número de campos separados por ";".

                int itemId = Integer.parseInt(fields[0]); // O(1), parse de string para int.
                Priority priority = Priority.valueOf(fields[1].toUpperCase()); // O(1), conversão para enum e maiúsculas.
                List<String> operations = new ArrayList<>(); // O(1), inicialização de lista vazia.
                for (int i = 2; i < fields.length; i++) { // O(M-2), itera sobre os campos restantes.
                    operations.add(fields[i]); // O(1) no caso médio, adiciona uma string à lista.
                }

                Article article = new Article(itemId, priority, operations); // O(1), criação de um objeto Article.
                articles.add(article); // O(1) no caso médio, adiciona o artigo à lista.
            }
        } catch (IOException e) { // O(1), exceções capturadas.
            e.printStackTrace(); // O(1), imprime as exceções.
        }
    }

    /**
     * Map workstations.
     *
     * @param filePath the file path
     */
    public void mapWorkstations(String filePath) {

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) { // O(1), inicialização do BufferedReader.
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) { // O(N), onde N é o número de linhas no ficheiro.
                if (isHeader) { // O(1), verifica se é a primeira linha.
                    isHeader = false; // O(1), atribuição.
                    continue; // O(1), salta para a próxima iteração.
                }

                String[] fields = line.split(";"); // O(M), onde M é o número de campos separados por ";".

                String workstationId = fields[0]; // O(1), acessa o primeiro campo.
                String operationName = fields[1]; // O(1), acessa o segundo campo.
                int time = Integer.parseInt(fields[2]); // O(1), parse de string para int.

                WorkStation workstation = new WorkStation(workstationId, operationName, time); // O(1), criação do objeto WorkStation.

                workstations.add(workstation); // O(1) no caso médio, adiciona a workstation à lista.
            }
        } catch (IOException e) { // O(1), exceções capturadas.
            e.printStackTrace(); // O(1), imprime a exceção.
        }
    }

    /**
     * Map boo.
     *
     * @param filePath the file path
     */
    public void mapBOO(String filePath) {
        try (Scanner scanner = new Scanner(new File(filePath))) {
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split("\\(");
                String[] firstThreeValues = parts[0].split(";");

                ArrayList<String> operationList = new ArrayList<>();
                ArrayList<String> subItemList = new ArrayList<>();

                for (int i = 1; i < parts.length; i++) {
                    String content = parts[i].split("\\)")[0];
                    String[] values = content.split(";");

                    if (i == 1) {
                        for (String value : values) {
                            operationList.add(value.trim());
                        }
                    } else if (i == 2) {
                        for (String value : values) {
                            subItemList.add(value.trim());
                        }
                    }
                }

                String[] operationsArray = operationList.toArray(new String[0]);
                String[] itemsArray = subItemList.toArray(new String[0]);

                booData.add(firstThreeValues);
                booData.add(operationsArray);
                booData.add(itemsArray);
            }
        } catch (IOException e) {
            System.err.println("Error reading file at: " + filePath);
            e.printStackTrace();
        }
    }

    /**
     * Map operations.
     *
     * @param filePath the file path
     */
    public void mapOperations(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                String[] fields = line.split(";");
                int operationId = Integer.parseInt(fields[0]);
                String operationName = fields[1];
                Operation operation = new Operation(operationId, operationName);
                operations.add(operation);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Map items.
     *
     * @param filePath the file path
     */
    public void mapItems(String filePath) {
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
                String itemName = fields[1];
                Article item = new Article(itemId, itemName);
                items.put(itemId, item);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    /**
     * Map activities.
     *
     * @param filePath the file path
     */
    public void mapActivities(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String headerLine = reader.readLine();

            if (headerLine == null) {
                throw new IllegalArgumentException("File is empty.");
            }

            String[] headers = headerLine.split(",");
            if (headers.length < 6) {
                throw new IllegalArgumentException("Insufficient number of columns in the CSV header.");
            }

            String line;
            Set<String> uniqueIds = new HashSet<>(); // To validate duplicate IDs

            while ((line = reader.readLine()) != null) {
                String[] values = parseCSVLine(line);

                if (values.length < 5) {
                    throw new IllegalArgumentException("Line with insufficient number of columns: " + line);
                }

                String id = values[0].trim();
                String description = values[1].trim();
                String durationStr = values[2].trim();
                String durationUnit = values[3].trim();
                String costStr = values[4].trim();

                if (id.isEmpty()) {
                    throw new IllegalArgumentException("Invalid ID in line: " + line);
                }
                if (!uniqueIds.add(id)) {
                    throw new IllegalArgumentException("Duplicate ID found: " + id);
                }

                if (description.isEmpty()) {
                    throw new IllegalArgumentException("Invalid description in line: " + line);
                }

                double duration;
                try {
                    duration = Double.parseDouble(durationStr);
                    if (duration < 0) {
                        throw new IllegalArgumentException("Invalid duration (must be positive) in line: " + line);
                    }
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid duration (not a valid number) in line: " + line);
                }

                double cost;
                try {
                    cost = Double.parseDouble(costStr);
                    if (cost < 0) {
                        throw new IllegalArgumentException("Invalid cost (must be non-negative) in line: " + line);
                    }
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid cost (not a valid number) in line: " + line);
                }

                // Validate duration unit: must be valid (e.g., "days", "hours")
                if (!durationUnit.matches("days|hours|weeks|week|day|hour|dia|semana|semanas|dias|hora|horas")) {
                    throw new IllegalArgumentException("Invalid duration unit in line: " + line);
                }

                List<String> predecessors = new ArrayList<>();
                if (values.length > 5 && values[5] != null) {
                    String predecessorsStr = values[5].trim().replaceAll("^\"|\"$", "");
                    if (!predecessorsStr.isEmpty()) {
                        predecessors.addAll(Arrays.asList(predecessorsStr.split(",")));
                    }
                }

                Activity activity = new Activity(
                        id,
                        description,
                        duration,
                        durationUnit,
                        cost,
                        predecessors
                );

                activities.add(activity);
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Error processing the CSV file: " + e.getMessage(), e);
        }
    }

    /**
     * Parses a single line of a CSV file into an array of strings.
     * @param line The input line from the CSV file as a {@code String}.
     * @return An array of strings representing the parsed fields from the CSV line.
     *  *         Each field corresponds to a column in the CSV line.
     */
    private String[] parseCSVLine(String line) {
        List<String> result = new ArrayList<>();
        boolean insideQuotes = false;
        StringBuilder currentField = new StringBuilder();

        for (char c : line.toCharArray()) {
            if (c == '\"') {
                insideQuotes = !insideQuotes;
            } else if (c == ',' && !insideQuotes) {
                result.add(currentField.toString().trim());
                currentField.setLength(0);
            } else {
                currentField.append(c);
            }
        }
        result.add(currentField.toString().trim());

        return result.toArray(new String[0]);
    }


    /**
     * Map orders from a CSV file.
     *
     * @param filePath the file path to the orders CSV file
     */
    public void mapOrders(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) { // Inicializa o BufferedReader.
            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                String[] fields = line.split(";");

                if (fields.length != 4) {
                    throw new IllegalArgumentException("Linha mal formatada: " + line);
                }

                try {
                    int orderId = Integer.parseInt(fields[0].trim()); // ID do pedido
                    int itemId = Integer.parseInt(fields[1].trim()); // ID do item
                    String priorityStr = fields[2].trim().toUpperCase(); // Prioridade
                    int quantity = Integer.parseInt(fields[3].trim()); // Quantidade

                    Priority priority;
                    try {
                        priority = Priority.valueOf(priorityStr); // Converte para enum
                    } catch (IllegalArgumentException e) {
                        throw new RuntimeException("Prioridade inválida no pedido ID: " + orderId + " -> " + priorityStr);
                    }

                    if (quantity <= 0) {
                        throw new IllegalArgumentException("Quantidade inválida no pedido ID: " + orderId + " -> " + quantity);
                    }

                    Order order = new Order(orderId, itemId, priority, quantity);
                    orders.add(order);

                } catch (NumberFormatException e) {
                    throw new RuntimeException("Erro de formato numérico na linha: " + line + " -> " + e.getMessage());
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler arquivo CSV de pedidos: " + e.getMessage());
        } catch (NumberFormatException e) {
            throw new RuntimeException("Erro ao converter número no arquivo CSV: " + e.getMessage());
        }
    }


    /**
     * Get orders.
     *
     * @return the orders
     */
    public List<Order> getOrders() {
        return orders; // O(1)
    }

    /**
     * Gets activities.
     *
     * @return the activities
     */
    public List<Activity> getActivities() {
        return activities; // O(1), retorna a lista de activities.
    }

    /**
     * Gets workstations.
     *
     * @return the workstations
     */
    public List<WorkStation> getWorkstations() {
        return workstations; // O(1), retorna a lista de workstations.
    }

    /**
     * Gets articles.
     *
     * @return the articles
     */
    public List<Article> getArticles() {
        return articles; // O(1), retorna a lista de artigos.
    }

    /**
     * Gets boo data.
     *
     * @return the boo data
     */
    public List<String[]> getBOOData() {
        return booData;
    }

    /**
     * Gets operations.
     *
     * @return the operations
     */
    public List<Operation> getOperations() {
        return operations;
    }

    /**
     * Gets items.
     *
     * @return the items
     */
    public Map<Integer, Article> getItems() {
        return items;
    }


    /**
     * Add new items to simulator.
     */
    public void addNewItemsToSimulator() {
        List<String[]> readInformation = booData;

        if (readInformation.isEmpty()) {
            throw new IllegalArgumentException("items.csv is empty!");
        }

        for (int i = 0; i < readInformation.size(); i += 3) {
            String[] firstThreeValues = readInformation.get(i);
            String[] operationsArray = readInformation.get(i + 1);

            int itemId = Integer.parseInt(firstThreeValues[1]);

            List<String> newOperations = new ArrayList<>();

            for (int j = 1; j < operationsArray.length; j += 2) {
                int operationID = Integer.parseInt(operationsArray[j]);
                String operationDescription = getOpDescByID(operationID);
                newOperations.add(operationDescription);
            }

            Article newItem = new Article(itemId, Priority.NORMAL, newOperations);

            articles.add(newItem);
        }
    }

    private String getOpDescByID(int operationId) {
        for (Operation operation : operations) {
            if (operation.getOperationID() == operationId) {
                return operation.getDescription();
            }
        }
        return null;
    }


    /**
     * Maps order items from a CSV file and associates them with their corresponding operations from orders_items.csv.
     *
     * @param ordersFilePath     the file path to the orders CSV file.
     * @param orderItemsFilePath the file path to the orders_items CSV file.
     * @return List of Articles ready for simulation.
     */
    public List<Article> mapOrderItems(String ordersFilePath, String orderItemsFilePath) {
        List<Article> orderItems = new ArrayList<>();
        Map<String, List<String>> operationsMap = new HashMap<>();

        // Carregar operações do ficheiro orders_items.csv
        try (BufferedReader br = new BufferedReader(new FileReader(orderItemsFilePath))) {
            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                String[] fields = line.split(";");
                if (fields.length < 2) {
                    throw new IllegalArgumentException("Malformed line in orders_items.csv: " + line);
                }

                String itemId = fields[0].trim();
                List<String> operations = new ArrayList<>();

                // Adiciona operações (a partir da 3ª coluna em diante)
                for (int i = 2; i < fields.length; i++) {
                    if (!fields[i].trim().isEmpty()) {
                        operations.add(fields[i].trim());
                    }
                }

                operationsMap.put(itemId, operations);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read orders_items.csv: " + e.getMessage());
        }

        // Carregar itens do ficheiro orders.csv
        try (BufferedReader br = new BufferedReader(new FileReader(ordersFilePath))) {
            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                String[] fields = line.split(";");
                if (fields.length != 4) {
                    throw new IllegalArgumentException("Malformed line in orders.csv: " + line);
                }

                try {
                    String itemId = fields[1].trim(); // ID do item
                    Priority priority = Priority.valueOf(fields[2].trim().toUpperCase()); // Prioridade
                    int quantity = Integer.parseInt(fields[3].trim()); // Quantidade

                    if (quantity <= 0) {
                        throw new IllegalArgumentException("Invalid quantity for item: " + itemId);
                    }

                    // Obter operações específicas para este item_id
                    List<String> operations = operationsMap.getOrDefault(itemId, Collections.singletonList("DefaultOperation"));

                    for (int i = 0; i < quantity; i++) {
                        Article article = new Article(itemId.hashCode(), priority, operations);
                        orderItems.add(article);
                    }

                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number format in orders.csv: " + line);
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException("Invalid priority or format in orders.csv: " + line);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read orders.csv: " + e.getMessage());
        }

        return orderItems;
    }

}
