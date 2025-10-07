package pt.ipp.isep.dei.lapr3.project.domain;

import java.io.FileWriter;
import java.io.IOException;

/**
 * The type Export project schedule.
 */
public class ExportProjectSchedule {

    /**
     * Exports the project schedule to a CSV file.
     * <p>
     * A complexidade temporal deste método é O(n * p), onde:
     * - n é o número de atividades
     * - p é o número médio de predecessores por atividade.
     *
     * @param scheduler o {@link ProjectScheduler} contendo os dados do cronograma calculados.
     * @param filename  o nome do arquivo CSV para exportação.
     */
    public void exportScheduleToCSV(ProjectScheduler scheduler, String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.append("act_id,cost,duration,es,ls,ef,lf,prev_act_id1,prev_act_id2,...\n");

            for (Activity activity : scheduler.getActivities()) {
                StringBuilder line = new StringBuilder();

                line.append(activity.getId()).append(",")
                        .append(activity.getCost()).append(",")
                        .append(activity.getDuration()).append(",")
                        .append(activity.getEarliestStart()).append(",")
                        .append(activity.getLatestStart()).append(",")
                        .append(activity.getEarliestFinish()).append(",")
                        .append(activity.getLatestFinish());

                for (String predId : activity.getPredecessors()) {
                    line.append(",").append(predId);
                }

                line.append("\n");

                writer.append(line.toString());
            }

        } catch (IOException e) {
            System.err.println("Error exporting data to CSV file: " + e.getMessage());
        }
    }
}