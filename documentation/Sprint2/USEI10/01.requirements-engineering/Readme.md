# USEI10 - Tracking material quantities (Binary Search Tree)


## 1. Requirements Engineering

_In this section, it is suggested to capture the requirement description and specifications as provided by the client as well as any further clarification on it. It is also suggested to capture the requirements acceptance criteria and existing dependencies to other requirements. At last, identify the involved input and output data and depicted an Actor-System interaction in order to fulfill the requirement._

### 1.1. User Story Description

The goal of this user story is to track and organize materials by quantity using a Binary Search Tree. The user must be able to sort and display the materials in increasing or decreasing order of their quantities, and in cases of ties, the BST should associate each quantity with a list of materials.

### 1.2. Customer Specifications and Clarifications

_Insert here any related specification and/or clarification provided by the client together with **your interpretation**. When possible, provide a link to such specifications/clarifications._

### 1.3. Acceptance Criteria

- AC1: Materials must be stored in a Binary Search Tree sorted by quantity.
- AC2: The user must be able to display the materials in increasing or decreasing order of quantities.
- AC3: Materials with the same quantity should be grouped under the same node

### 1.4. Found out Dependencies

- USEI08 - Build the complete production tree of a product.

### 1.5 Input and Output Data

#### Input Data:

- Material data: Material names and quantities extracted from the production tree.

#### Output Data:

- Sorted material listing: Materials are listed either in ascending or descending order of quantities, with ties grouped.

### 1.6. System Sequence Diagram (SSD)

_Insert here a SSD depicting the envisioned Actor-System interactions and throughout which data is inputted and outputted to fulfill the requirement. All interactions must be numbered._

![usei07-ssd-System_Sequence_Diagram__SSD____User_Story_USEI10.png](svg/usei07-ssd-System_Sequence_Diagram__SSD____User_Story_USEI10.png)
### 1.7 Other Relevant Remarks

- The Binary Search Tree must be efficient in both insertion and retrieval to handle larger datasets.
- Sorting in ascending or descending order depends on the user’s selection (in-order vs reverse in-order traversal).
