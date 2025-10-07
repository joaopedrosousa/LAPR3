package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.lapr3.project.domain.TimeCalculator;
import pt.ipp.isep.dei.lapr3.project.domain.WorkStation;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TimeCalculatorTest {

    private List<WorkStation> workStations;

    @BeforeEach
    void setUp() {
        workStations = new ArrayList<>();
    }

    @Test
    void testSingleOperationSingleWorkstation() {
        workStations.add(new WorkStation("ws1", "CUT", 50));
        TimeCalculator calculator = new TimeCalculator(workStations);
        calculator.printTotalOperationTimes();
    }

    @Test
    void testMultipleOperationsSingleWorkstation() {
        workStations.add(new WorkStation("ws1", "CUT", 50));
        workStations.add(new WorkStation("ws1", "DRILL", 30));

        TimeCalculator calculator = new TimeCalculator(workStations);
        calculator.printTotalOperationTimes();
    }

    @Test
    void testMultipleWorkstationsSameOperation() {
        workStations.add(new WorkStation("ws1", "CUT", 50));
        workStations.add(new WorkStation("ws2", "CUT", 40));
        workStations.add(new WorkStation("ws3", "CUT", 60));

        TimeCalculator calculator = new TimeCalculator(workStations);
        calculator.printTotalOperationTimes();
    }

    @Test
    void testMultipleOperationsMultipleWorkstations() {
        workStations.add(new WorkStation("ws1", "CUT", 50));
        workStations.add(new WorkStation("ws2", "CUT", 40));
        workStations.add(new WorkStation("ws3", "DRILL", 30));
        workStations.add(new WorkStation("ws4", "DRILL", 20));
        workStations.add(new WorkStation("ws5", "PACK", 100));

        TimeCalculator calculator = new TimeCalculator(workStations);
        calculator.printTotalOperationTimes();
    }

    @Test
    void testEmptyWorkstationList() {
        TimeCalculator calculator = new TimeCalculator(workStations);
        calculator.printTotalOperationTimes();
    }

    @Test
    void testNullWorkstationList() {
        TimeCalculator calculator = new TimeCalculator(null);
        calculator.printTotalOperationTimes();
    }

    @Test
    void testNegativeProcessingTime() {
        workStations.add(new WorkStation("ws1", "CUT", -50));
        workStations.add(new WorkStation("ws2", "DRILL", 30));

        TimeCalculator calculator = new TimeCalculator(workStations);
        calculator.printTotalOperationTimes();
    }

    @Test
    void testZeroProcessingTime() {
        workStations.add(new WorkStation("ws1", "CUT", 0));
        workStations.add(new WorkStation("ws2", "PACK", 100));

        TimeCalculator calculator = new TimeCalculator(workStations);
        calculator.printTotalOperationTimes();
    }
}
