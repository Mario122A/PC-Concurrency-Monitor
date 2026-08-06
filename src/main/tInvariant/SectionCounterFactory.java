package main.tInvariant;

public class SectionCounterFactory {

    public static SectionCounterInterface getSectionCounter(String segment, String[] segments) {
        if (segment != null && segments == null) {
            switch (segment.toUpperCase()) {
                case "S1":
                    return new SimpleSectionCounter(segment);
                case "S5":
                    return new SimpleSectionCounter(segment);
                default:
                    throw new IllegalArgumentException("Segmento invalido: " + segment);
            }
        } else if (segment == null && segments != null) {
            return SingletonComplexSectionCounter.getComplexSectionCounter(segments);
        } else {
            throw new IllegalArgumentException("Segmento o segmentos invalidos");
        }
    }
}
