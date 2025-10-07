# USEI02 - Implement a simulator

## 1. Requirements Engineering  

### 1.1. User Story Description

Implement a simulator that processes all the items.

### 1.2. Customer Specifications and Clarifications 

_Insert here any related specification and/or clarification provided by the client together with **your interpretation**. When possible, provide a link to such specifications/clarifications._

### 1.3. Acceptance Criteria

- AC1: The simulator should create a preliminary queue for each operation,
containing all the items, whose next operation (according to the sequential
production process) is that of the specified queue.
- AC2: The items in the queue should be assigned based on the processing
  availability to the available machine capable of performing the required operation faster, in the order of their entry into the queue.


### 1.4. Found out Dependencies

_Identify here any found out dependency to other US and/or requirements._

### 1.5 Input and Output Data

**Input Data:**
  * A list of products with operations and a list of machines.

**Output Data:**
  * Sucess of the operation.

### 1.6. System Sequence Diagram (SSD)


![USEI02-SSD](svg/usei02-System_Sequence_Diagram__SSD____Alternative_One.svg)

### 1.7 Other Relevant Remarks


