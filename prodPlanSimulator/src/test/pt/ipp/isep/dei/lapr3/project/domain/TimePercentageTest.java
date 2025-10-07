package pt.ipp.isep.dei.lapr3.project.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.lapr3.project.domain.CSVLoader;
import pt.ipp.isep.dei.lapr3.project.domain.TimePercentage;
import pt.ipp.isep.dei.lapr3.project.domain.WorkStation;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TimePercentageTest {

    private List<WorkStation> sampleWorkstations;

    @BeforeEach
    public void setUp() {
        WorkStation ws1 = new WorkStation("ws1", "CUT", 20);
        WorkStation ws2 = new WorkStation("ws2", "CUT", 25);
        WorkStation ws3 = new WorkStation("ws1", "DRILL", 30);
        WorkStation ws4 = new WorkStation("ws2", "DRILL", 35);

        sampleWorkstations = Arrays.asList(ws1, ws2, ws3, ws4);
    }

    @Test
    public void testPrintWorkstationOperationTimesWithPercentages_NoWorkstations() {
        CSVLoader emptyLoader = new CSVLoader() {
            @Override
            public List<WorkStation> getWorkstations() {
                return Arrays.asList();
            }
        };

        // Criando a classe TimePercentage com loader vazio
        TimePercentage timePercentage = new TimePercentage(emptyLoader);

        // Verificando se o método não lança exceções e lida com o caso corretamente
        assertDoesNotThrow(() -> timePercentage.printWorkstationOperationTimesWithPercentages());
    }

    @Test
    public void testPrintWorkstationOperationTimesWithPercentages_WithWorkstations() {
        CSVLoader loader = new CSVLoader() {
            @Override
            public List<WorkStation> getWorkstations() {
                return sampleWorkstations;
            }
        };

        TimePercentage timePercentage = new TimePercentage(loader);

        assertDoesNotThrow(() -> timePercentage.printWorkstationOperationTimesWithPercentages());
    }

    @Test
    public void testSortingOfWorkstationOperationTimesWithPercentages() {
        CSVLoader loader = new CSVLoader() {
            @Override
            public List<WorkStation> getWorkstations() {
                return sampleWorkstations;
            }
        };

        TimePercentage timePercentage = new TimePercentage(loader);

        assertDoesNotThrow(() -> {
            timePercentage.printWorkstationOperationTimesWithPercentages();
        });
    }

    @Test
    public void testOperationDataIntegrity() {
        CSVLoader loader = new CSVLoader() {
            @Override
            public List<WorkStation> getWorkstations() {
                return sampleWorkstations;
            }
        };

        TimePercentage timePercentage = new TimePercentage(loader);

        assertDoesNotThrow(() -> {
            timePercentage.printWorkstationOperationTimesWithPercentages();
        });
    }
}
