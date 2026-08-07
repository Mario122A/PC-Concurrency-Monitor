package main.tInvariant;

import main.model.Segment;

public class SimpleSection implements SectionInterface {
    private Segment segment;
    private int MAX_EXECUTIONS;

    public SimpleSection(Segment segment, int maxExecutions) {
        this.segment = segment;
        this.MAX_EXECUTIONS = maxExecutions;
    }

    public boolean isLastSequenceExecuted() {
        return segment.getTransitionCounter(0) == MAX_EXECUTIONS;
    }

    public void incrementTransitionCounter(int transitionIndex) {
        segment.incrementTransitionCounter(transitionIndex);
    }
}
