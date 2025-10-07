# USEI09 - Efficiently search for specific operations or materials

## 1. Requirements Engineering  

### 1.1. User Story Description

As a user, I want to be able to search for any specific operation or material in the
production tree to view its details quickly.

### 1.2. Customer Specifications and Clarifications 

_Insert here any related specification and/or clarification provided by the client together with **your interpretation**. When possible, provide a link to such specifications/clarifications._

### 1.3. Acceptance Criteria

- AC1 - Implement a map to associate each operation and material with a
unique identifier.
– AC2 - The map should allow for efficient retrieval of nodes by name or ID.
– AC3 - The search function should return the node type (Operation or Material), quantity (for materials), and parent operation if applicable.


### 1.4. Found out Dependencies

There is a dependency with the USEI08, as there needs to have a tree in order to search something.

### 1.5 Input and Output Data

**Input Data:**
  * A material or an operation.

**Output Data:**
  * The data of the input inserted.



