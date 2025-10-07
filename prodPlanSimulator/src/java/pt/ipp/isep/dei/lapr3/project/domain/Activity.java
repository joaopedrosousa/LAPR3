package pt.ipp.isep.dei.lapr3.project.domain;

import java.util.List;
import java.util.Objects;

/**
 * The type Activity.
 */
public class Activity {
    private final String id;
    private String description;
    private double duration;
    private String durationUnit;
    private double cost;
    private List<String> predecessors;

    // Attributes for forward and backward pass
    private double earliestStart;
    private double earliestFinish;
    private double latestStart;
    private double latestFinish;
    private double slack;

    /**
     * Instantiates a new Activity.
     *
     * @param id           the id
     * @param description  the description
     * @param duration     the duration
     * @param durationUnit the duration unit
     * @param cost         the cost
     * @param predecessors the predecessors
     */
    public Activity(String id, String description, double duration, String durationUnit,
                    double cost, List<String> predecessors) {
        this.id = id;
        this.description = description;
        this.duration = duration;
        this.durationUnit = durationUnit;
        this.cost = cost;
        this.predecessors = predecessors;
    }

    /**
     * Gets id.
     *
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * Gets description.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Gets duration.
     *
     * @return the duration
     */
    public double getDuration() {
        return duration;
    }

    /**
     * Gets duration unit.
     *
     * @return the duration unit
     */
    public String getDurationUnit() {
        return durationUnit;
    }

    /**
     * Gets cost.
     *
     * @return the cost
     */
    public double getCost() {
        return cost;
    }

    /**
     * Gets predecessors.
     *
     * @return the predecessors
     */
    public List<String> getPredecessors() {
        return predecessors;
    }

    /**
     * Gets earliest start.
     *
     * @return the earliest start
     */
    public double getEarliestStart() {
        return earliestStart;
    }

    /**
     * Gets earliest finish.
     *
     * @return the earliest finish
     */
    public double getEarliestFinish() {
        return earliestFinish;
    }

    /**
     * Gets latest start.
     *
     * @return the latest start
     */
    public double getLatestStart() {
        return latestStart;
    }

    /**
     * Gets latest finish.
     *
     * @return the latest finish
     */
    public double getLatestFinish() {
        return latestFinish;
    }

    /**
     * Gets slack.
     *
     * @return the slack
     */
    public double getSlack() {
        return slack;
    }

    /**
     * Sets description.
     *
     * @param description the description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Sets duration.
     *
     * @param duration the duration
     */
    public void setDuration(double duration) {
        this.duration = duration;
    }

    /**
     * Sets duration unit.
     *
     * @param durationUnit the duration unit
     */
    public void setDurationUnit(String durationUnit) {
        this.durationUnit = durationUnit;
    }

    /**
     * Sets cost.
     *
     * @param cost the cost
     */
    public void setCost(double cost) {
        this.cost = cost;
    }

    /**
     * Sets predecessors.
     *
     * @param predecessors the predecessors
     */
    public void setPredecessors(List<String> predecessors) {
        this.predecessors = predecessors;
    }

    /**
     * Sets earliest start.
     *
     * @param earliestStart the earliest start
     */
    public void setEarliestStart(double earliestStart) {
        this.earliestStart = earliestStart;
    }

    /**
     * Sets earliest finish.
     *
     * @param earliestFinish the earliest finish
     */
    public void setEarliestFinish(double earliestFinish) {
        this.earliestFinish = earliestFinish;
    }

    /**
     * Sets latest start.
     *
     * @param latestStart the latest start
     */
    public void setLatestStart(double latestStart) {
        this.latestStart = latestStart;
    }

    /**
     * Sets latest finish.
     *
     * @param latestFinish the latest finish
     */
    public void setLatestFinish(double latestFinish) {
        this.latestFinish = latestFinish;
    }

    /**
     * Sets slack.
     *
     * @param slack the slack
     */
    public void setSlack(double slack) {
        this.slack = slack;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Activity activity = (Activity) o;
        return Double.compare(duration, activity.duration) == 0 && Double.compare(cost, activity.cost) == 0 &&
                Objects.equals(id, activity.id) && Objects.equals(description, activity.description) &&
                Objects.equals(durationUnit, activity.durationUnit) && Objects.equals(predecessors, activity.predecessors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, description, duration, durationUnit, cost, predecessors);
    }

    @Override
    public String toString() {
        return "Activity{" +
                "id = " + id +
                ", description = '" + description + '\'' +
                ", duration = " + duration +
                " " + durationUnit +
                ", cost = " + cost +
                '}';
    }

}
