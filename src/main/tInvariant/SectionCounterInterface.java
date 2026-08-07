package main.tInvariant;

public interface SectionCounterInterface {
    public void incrementTransitionCounter();

    public int getCompletedSectionCounter();

    public boolean contains(String segment);
}
