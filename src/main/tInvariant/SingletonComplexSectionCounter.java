package main.tInvariant;

public class SingletonComplexSectionCounter implements SectionCounterInterface {
    private static SingletonComplexSectionCounter complexSectionCounter;
    private int counter;
    private String[] segments; // Nombre del segmento que contiene

    private SingletonComplexSectionCounter(String[] segments) {
        this.segments = segments;
        counter = 0;
    }

    public static SingletonComplexSectionCounter getComplexSectionCounter(String[] segments) {
        if (complexSectionCounter == null) {
            complexSectionCounter = new SingletonComplexSectionCounter(segments);
        }
        return complexSectionCounter;
    }

    public void incrementCompletedSectionCounter() {
        counter++;
    }

    public int getCompletedSectionCounter() {
        return counter;
    }

    public boolean contains(String segment) {
        for (int i = 0; i < segments.length; i++) {
            if (segments[i].equals(segment)) {
                return true;
            }
        }
        return false;
    }
}
