# USEI14 - Identify and prioritize critical path operations (Heap and Binary Tree)

## 1. Requirements Engineering

_In this section, it is suggested to capture the requirement description and specifications as provided by the client as well as any further clarification on it. It is also suggested to capture the requirements acceptance criteria and existing dependencies to other requirements. At last, identify the involved input and output data and depicted an Actor-System interaction in order to fulfill the requirement._

### 1.1. User Story Description

The goal of this user story is to identify and prioritize operations that are on the critical path of a production process. Operations are prioritized based on their dependency levels (depth) in the production tree to ensure efficient allocation of resources.

### 1.2. Customer Specifications and Clarifications

_Insert here any related specification and/or clarification provided by the client together with **your interpretation**. When possible, provide a link to such specifications/clarifications._

### 1.3. Acceptance Criteria

- AC1: Use a heap-based priority queue to store operations by their dependency levels (depth in the production tree).
- AC2: The critical path must be displayed in order of importance based on depth.

### 1.4. Found out Dependencies

- USEI08 - Build the complete production tree of a product.
- USEI13 - Calculate the total quantity of materials and time needed for the production.

### 1.5 Input and Output Data

#### Input Data:

- Production Tree: Nodes with their respective operation IDs, descriptions, and dependency levels.

#### Output Data:

- Critical Path Listing: Operations sorted by depth in descending order (from most essential to least essential).

### 1.6. System Sequence Diagram (SSD)

_Insert here a SSD depicting the envisioned Actor-System interactions and throughout which data is inputted and outputted to fulfill the requirement. All interactions must be numbered._

![usei07-ssd-System_Sequence_Diagram__SSD____User_Story_USEI14.svg](svg%2Fusei07-ssd-System_Sequence_Diagram__SSD____User_Story_USEI14.svg)
### 1.7 Other Relevant Remarks

- The Heap-based Priority Queue ensures efficient retrieval of the most critical operations.
- This feature can be used to allocate resources or perform quality checks on high-priority operations.
- The critical path sequence can be dynamically recalculated if the production tree is updated.
