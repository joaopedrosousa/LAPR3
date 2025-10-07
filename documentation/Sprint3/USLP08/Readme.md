# USLP8 - Domain Model

## 1. Requirements Engineering

### 1.1. User Story Description

As a Product Owner, I want to export the production planner simulator results to a text file that can be processed by USAC17.

### 1.2. Customer Specifications and Clarifications 

- The feature must export simulation results, including key production details, to a structured text file.
- The file format should be compatible with the requirements of USAC17.
- The system should handle large simulation data efficiently and log any issues during the export process.


### 1.3. Acceptance Criteria

1. The simulator generates detailed production planner results, including:

	* Order ID.
	* Item ID.
	* Total production time.
	* Waiting time.
	* Sequence of operations.

2. The results are exported to a structured text file in the format required by USAC17.
3. The export process is robust, handling large data sets without performance issues.
4. Any errors during the export process are logged for debugging purposes.

### 1.4 Found Out Dependencies

- USLP06: Provides the production planner simulator results.
- USEI15: Handles the prioritization of operations in the simulation.
- USEI12: Manages the dependencies and sequences between operations.
- USAC17: Consumes the exported file for further processing.
  
### 1.5 Input and Output Data

#### Input Data:

1. Production planner simulator results:

	* Order ID.
	* Item ID.
	* Total production time.
	* Waiting time.
	* Operation sequence.

#### Output Data:

1.  Text file:

	* Structured content based on simulation results.
	* Compatible format for USAC17.


### 1.6. System Sequence Diagram (SSD)

The SSD illustrates the interactions between the system and the user, from file input to simulation results.

### 1.7 Other Relevant Remarks

- The text file must follow a specific structure and naming convention as required by USAC17.
- Large data exports should be optimized to avoid memory issues or slow performance


## 2. OO Analysis

### 2.1. Relevant Domain Model Excerpt 
The domain model includes the following entities:

- Simulator: Generates production planner results.


- FileExporter: Manages the creation and writing of text files.

- SimulationLogger: Logs any issues or confirmations related to the export process.

## 3. Design - User Story Realization 

### 3.1. Rationale

**The rationale grounds on the SSD interactions and the identified input/output data.**

| Interaction ID | Question: Which class is responsible for... | Answer  | Justification (with patterns)  |
|:-------------  |:--------------------- |:------------|:---------------------------- |
| Step 1  		 |	Generating production planner simulation results	times						 |     Simulator	        |    Implements the simulation logic.                     |
| Step 2  		 |		 Exporting results to a text file	times					 |    FileExporter	         |       Encapsulates file-writing functionality.                     |
| Step 3  		 |		Logging issues or confirmations during export						 |     SimulationLogger		        |      Handles export-related logs.                       |                   |


### Systematization ##

Promoted software classes:

  * Simulator: Generates the simulation results.

  * FileExporter: Handles file export logic.

  * SimulationLogger: Logs outputs and updates.



## 3.2. Sequence Diagram (SD)

The SD illustrates the interactions between software components during the execution of the user story.
## 3.3. Class Diagram (CD)

The CD represents the main software classes and their relationships.

# 4. Tests 


**Test 1:** Validate File Export

	@Test
	public void testFileExport() {
    FileExporter exporter = new FileExporter("simulator_results.txt");
    boolean success = exporter.export(simulationResults);
    assertTrue(success);
	}



**Test 2:** Validate File Content Format

	@Test
	public void testFileContent() {
    FileExporter exporter = new FileExporter("simulator_results.txt");
    exporter.export(simulationResults);
    String content = Files.readString(Path.of("simulator_results.txt"));
    assertTrue(content.contains("OrderID,ItemID,TotalTime,WaitingTime"));
	}



**Test 3:**  Handle Large Simulation Data

	@Test
	public void testLargeDataExport() {
    FileExporter exporter = new FileExporter("large_simulator_results.txt");
    boolean success = exporter.export(largeSimulationResults);
    assertTrue(success);
	}

**Test 4:**
	@Test
	public void testExportErrorLogging() {
    FileExporter exporter = new FileExporter("/invalid/path/results.txt");
    boolean success = exporter.export(simulationResults);
    assertFalse(success);
    assertTrue(SimulationLogger.hasLogs());
	}



# 5. Construction (Implementation)

1. FileExporter Class

# 6. Integration and Demo 

1. Use the Simulator to generate production planner results.

2. Pass the results to the FileExporter to create the text file.

3. Verify the file's structure and content match the requirements of USAC17.



# 7. Observations

- Optimize the file-writing process for large simulation results.

- Ensure the exported file adheres to naming and formatting standards defined by USAC17.


