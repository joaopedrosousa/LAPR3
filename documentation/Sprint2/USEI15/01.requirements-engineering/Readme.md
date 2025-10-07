# USEI15 - Put the components into production in the simulator (AVL Tree)

## 1. Requirements Engineering  

### 1.1. User Story Description

The goal of this user story is to organize the components of the BOO tree into production, leveraging an AVL Tree for efficient storage and traversal. The system must use a hierarchical identifier strategy to represent the structure of the BOO tree.

### 1.2. Customer Specifications and Clarifications 

_Insert here any related specification and/or clarification provided by the client together with **your interpretation**. When possible, provide a link to such specifications/clarifications._

### 1.3. Acceptance Criteria

- AC1: Use a BST/AVL Tree to store operations by their dependency levels.
- AC2: Traversal of the AVL Tree must produce a sequence of operations for production, respecting the hierarchy.

### 1.4. Found out Dependencies

- USEI08 - Build the complete production tree of a product.
- USEI09 - Efficiently search for specific operations or materials.
- USEI13 - Calculate the total quantity of materials and time needed for the production.

### 1.5 Input and Output Data

**Input Data:**
- BOO Tree: Hierarchical representation of operations extracted from the production tree.
- Operations with Dependency Levels: Data from the production tree indicating dependency relationships.

**Output Data:**
- Production Sequence: Components retrieved in the correct order for production, respecting dependencies.

### 1.6. System Sequence Diagram (SSD)


![usei15-System_Sequence_Diagram__SSD____User_Story_USEI15.svg](svg%2Fusei15-System_Sequence_Diagram__SSD____User_Story_USEI15.svg)

### 1.7 Other Relevant Remarks

- The AVL Tree ensures balanced storage of operations, making insertions and retrievals efficient.
- The hierarchical identifier strategy guarantees that dependencies between components are respected.
- This approach supports dynamic updates to the BOO tree, recalculating the production sequence as needed.
