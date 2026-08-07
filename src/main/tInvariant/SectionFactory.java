package main.tInvariant;

import main.model.Segment;

public class SectionFactory {
    public static SectionInterface getSectionCounter(Segment segment, int MAX_TRANSITION_INVARIANTS) {
        if (segment != null) {
            switch (segment.getName()) {
                case "S1":
                    return new SimpleSection(segment, MAX_TRANSITION_INVARIANTS);
                case "S2":
                    return SingletonComplexSection.getSingletonComplexSection(segment, MAX_TRANSITION_INVARIANTS);
                case "S3":
                    return SingletonComplexSection.getSingletonComplexSection(segment, MAX_TRANSITION_INVARIANTS);
                case "S4":
                    return SingletonComplexSection.getSingletonComplexSection(segment, MAX_TRANSITION_INVARIANTS);
                case "S5":
                    return new SimpleSection(segment, MAX_TRANSITION_INVARIANTS);
                default:
                    return null;
            }
        }
        return null;
    }
}
