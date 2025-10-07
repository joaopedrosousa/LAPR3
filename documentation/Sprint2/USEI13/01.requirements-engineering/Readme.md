# USEI13 - Calculate the total quantity of materials needed for the production

## 1. Requirements Engineering

_In this section, it is suggested to capture the requirement description and specifications as provided by the client as well as any further clarification on it. It is also suggested to capture the requirements acceptance criteria and existing dependencies to other requirements. At last, identify the involved input and output data and depicted an Actor-System interaction in order to fulfill the requirement._

### 1.1. User Story Description

The goal of this user story is to calculate and present the total quantity of materials and time required for a production process based on a production tree. This calculation must include the total materials used and the total operational time needed for the production.
### 1.2. Customer Specifications and Clarifications

_Insert here any related specification and/or clarification provided by the client together with **your interpretation**. When possible, provide a link to such specifications/clarifications._

### 1.3. Acceptance Criteria

- Recursive traversal of the production tree is correctly implemented.
- Material totals are accurately calculated and displayed.
- The output clearly separates totals for materials and operations.

### 1.4. Found out Dependencies

- USEI08 - Build the complete production tree of a product.
- USEI12 - Update material quantities in the production tree.


### 1.5 Input and Output Data

#### Input Data:

- Production Tree: Represents the operations and materials required for production, including their dependencies and quantities.

#### Output Data:

- Material Totals: The summed quantity of each material required.

### 1.6. System Sequence Diagram (SSD)

_Insert here a SSD depicting the envisioned Actor-System interactions and throughout which data is inputted and outputted to fulfill the requirement. All interactions must be numbered._

![usei13-ssd-System_Sequence_Diagram__SSD____User_Story_USEI13.svg](svg%2Fusei13-ssd-System_Sequence_Diagram__SSD____User_Story_USEI13.svg)

### 1.7 Other Relevant Remarks

- Calculations must be dynamic, considering any updates to material quantities or operation dependencies.
- Results should facilitate decision-making and optimization in production planning.
- The system should handle cases with missing data (e.g., no machines for an operation) gracefully, either by logging or defaulting.



