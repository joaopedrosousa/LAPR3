# USEI06-Present average execution times per operation and the corresponding waiting times


## 1. Requirements Engineering

_In this section, it is suggested to capture the requirement description and specifications as provided by the client as well as any further clarification on it. It is also suggested to capture the requirements acceptance criteria and existing dependencies to other requirements. At last, identify the involved input and output data and depicted an Actor-System interaction in order to fulfill the requirement._

### 1.1. User Story Description

The goal of this user story is to calculate and present the average execution times per operation and the corresponding waiting times in the simulation system.

### 1.2. Customer Specifications and Clarifications

_Insert here any related specification and/or clarification provided by the client together with **your interpretation**. When possible, provide a link to such specifications/clarifications._

### 1.3. Acceptance Criteria

There's no acceptance criteria.

### 1.4. Found out Dependencies

- USEI02 - Implement a simulator that processes all the items.
- USEI03 - Calculate the total production time for the items.
- USEI04 - Calculate execution times by each operation.

### 1.5 Input and Output Data

#### Input Data:

- Item file (artigos.csv): Contains the item ID, priority, and sequence of operations.
- Machine file (maquinas.csv): Contains the machine ID, the operation it can perform, and the execution time for that operation.
- Queue entry times: Dynamically recorded during the simulator's execution.

#### Output Data:

- Average execution time for each operation.
- Average waiting time per operation.

### 1.6. System Sequence Diagram (SSD)

_Insert here a SSD depicting the envisioned Actor-System interactions and throughout which data is inputted and outputted to fulfill the requirement. All interactions must be numbered._

![usei06-ssd-System_Sequence_Diagram__SSD____User_Story_USEI06.svg](svg%2Fusei06-ssd-System_Sequence_Diagram__SSD____User_Story_USEI06.svg)

### 1.7 Other Relevant Remarks

- The average execution and waiting times may vary depending on different simulations and machine configurations.
- These calculations should be performed after the simulation's complete execution, ensuring that all items have been processed.
- This data can be used for future optimization of the production process.



