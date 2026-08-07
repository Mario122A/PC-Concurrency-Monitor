package main.tInvariant;

public class SectionCounterFactory {

    public static SectionCounterInterface getSectionCounter(String[] segments) {
        if (segments == null || segments.length == 0) {
            throw new IllegalArgumentException("Array de segmentos no puede ser null o vacio");
        }
        if (segments.length == 1) {
            switch (segments[0].toUpperCase()) {
                case "S1":
                    return new SimpleSectionCounter(segments[0]);
                case "S5":
                    return new SimpleSectionCounter(segments[0]);
                default:
                    throw new IllegalArgumentException("Segmento invalido: " + segments[0]);
            }
        } else {
            return SingletonComplexSectionCounter.getComplexSectionCounter(segments);
        }
    }
}
