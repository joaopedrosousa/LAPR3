# USLP06 - Domain Model

## 1. Requirements Engineering

### 1.1. User Story Description

As a Product Owner, I want to read the file orders.csv and, using previously developed features, namely the ones resulting from USEI15 and USEI12, simulate the production of the items required to accomplish the orders. The workstation operation times should be imported from Oracle SGBD (using ODBC).


### 1.2. Customer Specifications and Clarifications 

- The feature should enable reading a CSV file containing orders and simulate production based on the priority and quantity of items. 
-  Workstation operation times must be retrieved from the Oracle database via ODBC, and the simulation must consider dependencies and priorities.

### 1.3. Acceptance Criteria

1. The system reads the file orders.csv in the format <order_id,item_id,priority,qtd>.

2. Workstation operation times are imported successfully from the Oracle database.

3. The simulation processes the production sequence based on the priority and item dependencies.

4. Accurate output is generated based on the simulated production.

### 1.4 Found Out Dependencies

USEI15: Implements the logic for prioritizing operations in the simulation.

USEI12: Defines the dependencies between operations and handles their sequence.

USLP07: May use simulation data to calculate average production times.

### 1.5 Input and Output Data

#### Input Data:

- orders.csv: A CSV file with the format:

- Workstation operation times retrieved from the Oracle database.

#### Output Data:

- Production simulation results: Sequence of operations and total production time for each order.

- Logs or a report summarizing the simulation.


### 1.6. System Sequence Diagram (SSD)

The SSD illustrates the interactions between the system and the user, from file input to simulation results.

### 1.7 Other Relevant Remarks

- The operation times must be updated regularly to ensure accurate simulation results.

- The simulation tool must be able to handle large input files efficiently.


## 2. OO Analysis

### 2.1. Relevant Domain Model Excerpt 
The domain model includes the following entities:

- Order: Represents an order with attributes such as order_id, item_id, priority, and quantity.

- Workstation: Includes operation times retrieved from the Oracle database.

- Simulator: Implements the logic for processing orders and simulating production.

### 2.2. Other Remarks

- The Simulator class must integrate functionality from USEI15 and USEI12 to ensure dependencies and priorities are correctly handled.



## 3. Design - User Story Realization 

### 3.1. Rationale

**The rationale grounds on the SSD interactions and the identified input/output data.**

| Interaction ID | Question: Which class is responsible for... | Answer  | Justification (with patterns)  |
|:-------------  |:--------------------- |:------------|:---------------------------- |
| Step 1  		 |	Reading the CSV file						 |     OrderFileReader        |    Encapsulates file-reading functionality                          |
| Step 2  		 |		Importing workstation operation times					 |    DatabaseConnector         |       Handles database interaction via ODBC                       |
| Step 3  		 |		Processing simulation logic					 |     Simulator        |      Implements production simulation                        |
| Step 4  		 |		Logging or outputting simulation results					 |   SimulationLogger          |        Manages output data                      |


### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are:

* OrderFileReader

* DatabaseConnector

* Simulator

* SimulationLogger


## 3.2. Sequence Diagram (SD)

The SD illustrates the interactions between software components during the execution of the user story.
## 3.3. Class Diagram (CD)

The CD represents the main software classes and their relationships.

# 4. Tests 


**Test 1:** Ensure the system correctly reads the orders.csv file.

	@Test
	public void testOrderFileReading() {
    OrderFileReader reader = new OrderFileReader("orders.csv");
    List<Order> orders = reader.readOrders();
    assertEquals(2, orders.size()); // Assuming 2 orders in the file
	}
**Test 2:** Validate that workstation operation times are imported correctly from the Oracle database.

	@Test
	public void testDatabaseConnection() {
    DatabaseConnector dbConnector = new DatabaseConnector("OracleDSN");
    List<Workstation> workstations = dbConnector.getOperationTimes();
    assertFalse(workstations.isEmpty());
	}

**Test 3:** Simulate production and check for correct output.

	@Test
	public void testProductionSimulation() {
    Simulator simulator = new Simulator();
    SimulationResult result = simulator.simulate(orders);
    assertNotNull(result);
    assertTrue(result.getTotalTime() > 0);
	}


# 5. Construction (Implementation)

- OrderFileReader: Implements file parsing logic.

- DatabaseConnector: Uses ODBC for database interaction.

- Simulator: Implements simulation using data from orders and workstation times.

- SimulationLogger: Outputs results to logs or reports.

# 6. Integration and Demo 

- The Simulator class integrates with OrderFileReader for input and DatabaseConnector for operation times.

- A demo includes reading orders.csv, simulating production, and displaying results.

# 7. Observations

- Consider implementing parallel processing for large files to improve performance.

- Future work may include integrating with real-time systems to update operation times dynamically.