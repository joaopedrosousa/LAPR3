# USEI08 - Implement an improvment for the simulator

## 3. Design - User Story Realization 

### 3.1. Rationale

_**Note that SSD - Alternative One is adopted.**_

| Interaction ID | Question: Which class is responsible for...   | Answer              | Justification (with patterns)                                                                                 |
|:---------------|:----------------------------------------------|:--------------------|:--------------------------------------------------------------------------------------------------------------|
| Step 1  		     | 	... interacting with the actor?              | SimulatorUI         | Pure Fabrication: there is no reason to assign this responsibility to any existing class in the Domain Model. |
| 			  		        | 	... coordinating the US?                     | SimulatorController | Controller                                                                                                    |
| Step 2  		     | 							                                       |                     |                                                                                                               |
| Step 3  		     | 	...saving the inputted data?                 | Simulator           | IE: object created in step 1 has its own data.                                                                |
| Step 4  		     | 							                                       |                     |                                                                                                               |              
| Step 5  		     | 	... validating all data (local validation)?  | Simulator           | IE: owns its data.                                                                                            | 
| 			  		        | 	... validating all data (global validation)? | Simulator           | IE:                                                                                                           |
| Step 6  		     | 	... informing operation success?             | SimulatorUI         | IE                                                                                                            | 


### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are: 

* Workstatioon

Other software classes (i.e. Pure Fabrication) identified: 

* Simulator
* SimulatorUI
* SimulatorController
* Article


## 3.2. Sequence Diagram (SD)

_**Note that SSD - Alternative One is adopted.**_

### Full Diagram

It uses Interaction Occurrence (a.k.a. Interaction Use).

**Implement an improved simulator**

![Sequence Diagram - Partial - Implement a simulator](svg/usei08-sequence-diagram.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/usei08-class-diagram.svg)