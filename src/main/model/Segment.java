package main.model;

/**
 * Corresponde a los segmentos de la Red de Petri. Se componen de una secuencia
 * transiciones de la red y una determinada cantidad de hilos que trabajan
 * con el segmento.
 */
public class Segment {
    private final String name;
    private final int[] transitionSequence;
    private final int threadNumber;
    private final int[] transitionCounter;

    /**
     * Constructor del Segmento.
     * <p>
     * Inicializa el segmento el cual debe ser asignado a un número determinado
     * de hilos de la clase Shooter. Se debe establecer el nombre del segmento,
     * la secuencia de transiciones que componen al segmento y el número de hilos
     * responsables del segmento.
     * </p>
     * 
     * @param name               Nombre del segmento.
     * @param transitionSequence Array de índices correspondientes a la secuencia de
     *                           transiciones que componen al segmento.
     * @param nThread            Número de hilos responsables del segmento.
     */
    public Segment(String name, int[] transitionSequence, int nThread) {
        this.name = name;
        this.transitionSequence = transitionSequence;
        this.threadNumber = nThread;
        this.transitionCounter = new int[transitionSequence.length];
        for (int i = 0; i < transitionSequence.length; i++) {
            this.transitionCounter[i] = 0;
        }
    }

    /**
     * Getter que devuelve el array de índices de las transiciones del segmento.
     * 
     * @return Array correspondiente a la secuencia de transiciones del segmento.
     */
    public int[] getTransitionSequence() {
        return transitionSequence;
    }

    /**
     * Getter del nombre del segmento.
     * 
     * @return Nombre del segmento.
     */
    public String getName() {
        return name;
    }

    /**
     * Getter del número de hilos responsables del segmento.
     * 
     * @return Cantidad de hilos responsables del segmento.
     */
    public int getThreadNumber() {
        return threadNumber;
    }

    public void incrementTransitionCounter(int transitionIndex) {
        transitionCounter[transitionIndex]++;
    }

    public int getTransitionCounter(int transitionIndex) {
        return transitionCounter[transitionIndex];
    }
}
