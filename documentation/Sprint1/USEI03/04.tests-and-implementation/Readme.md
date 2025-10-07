# USEI02 - Implement a method to calculate the total production time for the items

## 4. Tests 

n/a


## 5. Construction (Implementation)

### Getter getTotalProductionTime()

```java
public int getTotalProductionTime() {
        return workStations.stream().mapToInt(WorkStation::getTotalProductionTime).sum();
    }

```
## 6. Integration and Demo 

n/a
## 7. Observations

n/a