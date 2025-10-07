# OO Analysis

The construction process of the domain model is based on the client specifications, especially the nouns (for _concepts_) and verbs (for _relations_) used. 

## Rationale to identify domain conceptual classes
To identify domain conceptual classes, start by making a list of candidate conceptual classes inspired by the list of categories suggested in the book "Applying UML and Patterns: An Introduction to Object-Oriented Analysis and Design and Iterative Development". 


### _Conceptual Class Category List_

**Business Transactions**

* Order
* Production planning module

---

**Transaction Line Items**

* Production Order

        Represents individual orders for production items, detailing what needs to be produced.

---

**Product/Service related to a Transaction or Transaction Line Item**

* Product 

        Represents the final items being manufactured.

* Component

        Represents parts or materials that are used to build a product.


---

**Transaction Records**

* Production Order Record

        Keeps track of specific orders made in the system.


---  

**Roles of People or Organizations**

* Customer 

        The person or entity placing an order.

* Production manager

        Oversees the production process and ensures orders are fulfilled.

* Plant floor manager

        Manages operations on the shop floor.
* Administrator

        Manages the system and user access.

---

**Places**

* Factory plant

        The overall facility where production occurs.
* Plant floor

        The specific area within the factory where manufacturing takes place.
---

**Noteworthy Events**

* Manufacturing operation

        Represents a key event in the production process, such as assembling or quality checking.

---

**Physical Objects**

* Station

        A designated area where specific manufacturing tasks are performed.
* Bill of materials

        A document that lists all components needed for the production of a product.

* Production Unit

        Represents the physical entity responsible for producing goods.
---

**Descriptions of Things**

* Production Specifications

        Detailed descriptions of how products should be made.

---

**Catalogs**

* Product Catalog

        A listing of all products available for order.

---

**Containers**

* Order Container

        Groups various orders together for processing.

---

**Elements of Containers**

* Order Item

        Represents individual items within an order.

---

**Organizations**

* KeepItSimple Solutions

        The company developing the software.

---

**Other External/Collaborating Systems**

* ERP System

        Other software systems that may interact with the production management system.


---

**Records of finance, work, contracts, legal matters**

* Contractual Agreement

        Represents the legal agreements made with customers.


---

**Financial Instruments**

* Invoice

        Represents the billing information for orders.

---

**Documents mentioned/used to perform some work**

* Production plan

        Outlines the production schedule and workflow.

* Bill of materials

        Specifies the components needed for a product.


---


## Rationale to identify associations between conceptual classes

An association is a relationship between instances of objects that indicates a relevant connection and that is worth of remembering, or it is derivable from the List of Common Associations: 

* **_A_** is physically or logically part of **_B_**
* **_A_** is physically or logically contained in/on **_B_**
* **_A_** is a description for **_B_**
* **_A_** known/logged/recorded/reported/captured in **_B_**
* **_A_** uses or manages or owns **_B_**
* **_A_** is related with a transaction (item) of **_B_**
* etc.


| Concept (A) 		     |       Association   	       |       Concept (B) |
|--------------------|:---------------------------:|------------------:|
| Customer                      | places an order                                  | Order                   |
| Order                         | includes                                         | Product                 |
| Order                         | is associated with                               | Production Order        |
| Production Order              | is based on                                     | Bill of Materials       |
| Production Order              | specifies operations                             | Manufacturing Operations |
| Production Plan               | outlines                                         | Production Order        |
| Production Unit               | is part of                                      | Factory Plant           |
| Factory Plant                 | contains                                        | Plant Floor             |
| Plant Floor                   | is composed of                                  | Station                 |
| Station                       | performs                                        | Manufacturing Operations |
| Manufacturing Operations       | are part of                                     | Bill of Operations      |
| Bill of Materials             | defines components for                          | Product                 |
| Production Planning Module     | generates                                       | Production Plan         |
| Product                       | is produced in                                  | Production Unit         |





## Domain Model

**Do NOT forget to identify concept atributes too.**

**Insert the Domain Model diagram in SVG format below.**

![Domain Model](domain-model.svg)