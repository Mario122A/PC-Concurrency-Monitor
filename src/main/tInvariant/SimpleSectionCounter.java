package main.tInvariant;

public class SimpleSectionCounter implements SectionCounterInterface {
    int counter;
    String segment; // Nombre del segmento que contiene

    public SimpleSectionCounter(String segment) {
        this.segment = segment;
        counter = 0;
    }

    public void incrementCompletedSectionCounter() {
        counter++;
    }

    public int getCompletedSectionCounter() {
        return counter;
    }

    public boolean contains(String segment) {
        if (segment == null) {
            return false;
        }
        return this.segment.equals(segment);
    }
}
