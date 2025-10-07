# USEI12 - Update material quantities in the production tree


## 1. Requirements Engineering  

### 1.1. User Story Description

As a user, I want to be able to search for any specific operation or material in the
production tree to view its details quickly.

### 1.2. Customer Specifications and Clarifications 

_Insert here any related specification and/or clarification provided by the client together with **your interpretation**. When possible, provide a link to such specifications/clarifications._

### 1.3. Acceptance Criteria

- AC1 - Allow users to specify a new quantity for a material, which should
then update the respective node in the production tree.
– AC2 - The system should handle any cascading updates or dependencies
efficiently.

### 1.4. Found out Dependencies

There is a dependency with the USEI08, as there needs to have a tree in order to update a quantity for the respective tree node.

### 1.5 Input and Output Data

**Input Data:**
  * A material.
  * The new quantity.

**Output Data:**
  * The data of the input inserted.



