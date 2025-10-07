# Supplementary Specification (FURPS+)

## Functionality
_Specifies functionalities that:  
&nbsp; &nbsp; (i) are common across several US/UC;  
&nbsp; &nbsp; (ii) are not related to US/UC, namely: Audit, Reporting and Security._

- Audit: 
The system must be able to log all operations performed, such as the creation, modification, and deletion of orders, components, materials, and production units. These logs should include details like the responsible user and timestamp.

- Reports:
 It should allow the generation of reports for production, materials, order status, and manufacturing operations to facilitate monitoring and decision-making.


- Security:
 The system needs to control access through user authentication, allowing permission levels for different roles to ensure data protection.

## Usability 

_Evaluates the user interface. It has several subcategories,
among them: error prevention; interface aesthetics and design; help and
documentation; consistency and standards._

- Error Prevention: It should provide clear error messages for invalid inputs and form validations to avoid incorrect data entry.

- Aesthetic and Interface Design: The interface should be user-friendly, with an intuitive layout and colors that facilitate navigation and element distinction.

- Help and Documentation: The system should include a help section or user guide, offering instructions for complex operations and features.

- Consistency and Standards: The interface should follow a consistent design across all screens, maintaining standardization in buttons, fonts, icons, and naming conventions.

## Reliability

_Refers to the integrity, compliance and interoperability of the software. The requirements to be considered are: frequency and severity of failure, possibility of recovery, possibility of prediction, accuracy, average time between failures._

- Failure Frequency and Severity: The system should have a minimal failure rate, with quick recovery mechanisms to minimize interruptions.

- Accuracy: The system must ensure that calculations for production, inventory, and delivery are accurate, avoiding record inconsistencies.

- MTBF (Mean Time Between Failures): The system is expected to operate without failures for extended periods, with periodic reviews to ensure stability.

## Performance

_Evaluates the performance requirements of the software, namely: response time, start-up time, recovery time, memory consumption, CPU usage, load capacity and application availability._

- Memory and CPU Usage: The system should optimize resource usage to avoid overloading the hardware.

- Load Capacity: It must support a significant volume of data and multiple simultaneous users without performance degradation.

## Supportability

_The supportability requirements gathers several characteristics, such as:
testability, adaptability, maintainability, compatibility,
configurability, installability, scalability and more._

- Testability: The system should include functionalities that allow for the creation of unit and integration tests to verify its integrity.

- Adaptability and Maintainability: The code should be modular and well-documented, facilitating future adaptation and maintenance.

- Compatibility: The system should be compatible with major browsers and operating systems, ensuring universal access.

- Scalability: It should allow expansion to include more functionalities and support more users as the company grows.
## +

### Design Constraints

_Specifies or constraints the system design process. Examples may include: programming languages, software process, mandatory standards/patterns, use of development tools, class library, etc._

- Programming Language: The system will be developed using Java to ensure flexibility and efficiency.

- Standards and Methodologies: Adopt the agile SCRUM methodology, with weekly sprints and regular reviews, allowing for frequent adjustments and stakeholder interaction.

- Development Tools: Use tools like Git for version control and appropriate integrated development environments (IDEs).

### Implementation Constraints

_Specifies or constraints the code or construction of a system such
such as: mandatory standards/patterns, implementation languages,
database integrity, resource limits, operating system._

- Code Standards: Follow best programming practices and coding standards to ensure readability and maintainability.

- Database: It should ensure data integrity by implementing appropriate constraints for foreign keys and business rules.

- Operating System: It should be compatible with both Windows and Linux operating systems for greater implementation flexibility.

### Interface Constraints

_Specifies or constraints the features inherent to the interaction of the
system being developed with other external systems._

- Integration with External Systems: The system must be able to export and import data in common formats (such as CSV or XML) to integrate with other systems, like ERP.

- APIs: It should offer APIs to allow integration with external platforms, such as inventory management software and suppliers.

### Physical Constraints

_Specifies a limitation or physical requirement regarding the hardware used to house the system, as for example: material, shape, size or weight._

- Required Hardware: The system should run on servers with adequate storage capacity to support the database and sufficient memory to handle real-time processing.
