# USEI02 - Implement a method to calculate the total production time for the items

## 3. Design - User Story Realization 

### 3.1. Rationale

_**Note that SSD - Alternative One is adopted.**_

| Interaction ID | Question: Which class is responsible for...   | Answer            | Justification (with patterns)                                                                                 |
|:---------------|:----------------------------------------------|:------------------|:--------------------------------------------------------------------------------------------------------------|
| Step 1  		     | 	... interacting with the actor?              | ??                | Pure Fabrication: there is no reason to assign this responsibility to any existing class in the Domain Model. |
| 			  		        | 	... coordinating the US?                     | ??                | Controller                                                                                                    |
| 			  		        | 	... instantiating a new Vehicle?             | VehicleRepository | IE: knows/has its own Vehicles                                                                                |
| Step 2  		     | 							                                       |                   |                                                                                                               |
| Step 3  		     | 	...saving the inputted data?                 | ??                | IE: object created in step 1 has its own data.                                                                |
| Step 4  		     | 							                                       |                   |                                                                                                               |              
| Step 5  		     | 	... validating all data (local validation)?  | Machine           | IE: owns its data.                                                                                            | 
| 			  		        | 	... validating all data (global validation)? | ??                | IE:                                                                                    | 
| 			  		        | 	... saving the created vehicle?              | ??                | IE:                                                                                    | 
| Step 6  		     | 	... informing operation success?             | ??                | IE:                                                                     | 

### Systematization ##

According to the taken rationale, the conceptual classes promoted to software classes are: 

* 

Other software classes (i.e. Pure Fabrication) identified: 

*   
* 


## 3.2. Sequence Diagram (SD)

_**Note that SSD - Alternative One is adopted.**_

### Full Diagram

This diagram shows the full sequence of interactions between the classes involved in the realization of this user story.

![Sequence Diagram - Full](svg/us006-sequence-diagram-full.svg)

### Split Diagrams

The following diagram shows the same sequence of interactions between the classes involved in the realization of this user story, but it is split in partial diagrams to better illustrate the interactions between the classes.

It uses Interaction Occurrence (a.k.a. Interaction Use).

**Implement a simulation**

![Sequence Diagram - Partial - Implement a simulator](svg/usei02-sequence-diagram-partial.svg)

## 3.3. Class Diagram (CD)

![Class Diagram](svg/us006-class-diagram.svg)