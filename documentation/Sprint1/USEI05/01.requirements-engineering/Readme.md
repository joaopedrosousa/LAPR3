# USEI05 - List of workstations with total time of operation, and percentages relative to the operation time and total execution time

## 1. Requirements Engineering  

### 1.1. User Story Description

Present a list of workstations with total time of operation, and percentages
relative to the operation time and total execution time, sorted in ascending
order of the percentage of execution time relative to the total time.

### 1.2. Customer Specifications and Clarifications 

nd

### 1.3. Acceptance Criteria

- AC1 : Retrieve Workstations: Get the list of workstations and their associated operations from the CSV loader.

- AC2 : Calculate Total Execution Times: For each workstation, calculate the total execution time for each operation and the overall total time for that workstation.

- AC3 : Calculate Percentages: For each operation, compute the percentage of execution time relative to the total operation time.

- AC4 : Sort the Results: Sort the workstations based on their percentage of execution time relative to the total time in ascending order.


### 1.4. Found out Dependencies

- USEI01: Define the adequate data structures to store the information imported
  from the files.


### 1.5 Input and Output Data

**Output Data:**
  * Table with a list of workstations with total time of operation, and percentages
    relative to the operation time and total execution time, sorted in ascending
    order of the percentage of execution time relative to the total time.

### 1.6. System Sequence Diagram (SSD)

![usei05-System_Sequence_Diagram__SSD____Execution_Times_Calculation.svg](svg%2Fusei05-System_Sequence_Diagram__SSD____Execution_Times_Calculation.svg)

### 1.7 Other Relevant Remarks


