package main.tInvariant;

public class SimpleSectionCounter implements SectionCounterInterface {
    int transitionCounter;
    int sectionCounter;
    String segment; // Nombre del segmento que contiene

    public SimpleSectionCounter(String segment) {
        this.segment = segment;
        transitionCounter = 0;
        sectionCounter = 0;
    }

    public void incrementTransitionCounter() { // cada dos cuentas de disparo de transición cuenta ESTO NO FUNCIONA EN
        // SECCION 5 SOLO FUNCIONA EN SECCION 1 PORQUE TIENE 2 TRANSICIONES, LA 5 TIENE
        // SOLO 1 TRANSICION
        transitionCounter++;
        if (transitionCounter == 2) {
            sectionCounter++;
            transitionCounter = 0;
        }
    }

    public int getCompletedSectionCounter() {
        return sectionCounter;
    }

    public boolean contains(String segment) {
        if (segment == null) {
            return false;
        }
        return this.segment.equals(segment);
    }
}
