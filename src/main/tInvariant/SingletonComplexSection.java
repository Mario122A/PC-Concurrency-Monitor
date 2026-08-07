package main.tInvariant;

import java.util.ArrayList;

import main.model.Segment;

public class SingletonComplexSection implements SectionInterface {
    private final ArrayList<Segment> segments;
    private int MAX_EXECUTIONS;
    private static SingletonComplexSection section;

    public static SingletonComplexSection getSingletonComplexSection(Segment segment, int maxExecutions) {
        if (section == null) {
            section = new SingletonComplexSection(segment, maxExecutions);
            return section;
        } else {
            section.addSegment(segment);
            return section;
        }
    }

    private SingletonComplexSection(Segment segment, int maxExecutions) {
        this.segments = new ArrayList<>();
        this.segments.add(segment);
        this.MAX_EXECUTIONS = maxExecutions;
    }

    public boolean isLastSequenceExecuted() {
        int total = 0;
        for (Segment segment : segments) {
            total += segment.getTransitionCounter(0);
        }
        return total == MAX_EXECUTIONS;
    }

    public void incrementTransitionCounter(int transitionIndex) {
        for (Segment segment : segments) {
            for (int transition : segment.getTransitionSequence()) {
                if (transition == transitionIndex) {
                    segment.incrementTransitionCounter(transition);
                }
            }
        }
    }

    public void addSegment(Segment segment) {
        if (segment != null) {
            this.segments.add(segment);
        }
    }

}
