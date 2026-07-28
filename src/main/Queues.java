package main;

public class Queues {
    private final TransitionSemaphore[] queues; // Array of semaphores (one per transition)
    private final int maxTransitions;

    /**
     * Constructor de las Colas de espera
     * <p>
     * Inicializa las colas de espera por cada transición de la red de Petri. Cada
     * transición le corresponde una cola de espera de la clase TransitionQueue y
     * debe
     * tener un contador de hilos esperando.
     * </p>
     * 
     * @param transitions Cantidad de transiciones de la red de Petri.
     */
    public Queues(int transitions) {
        this.queues = new TransitionSemaphore[transitions];
        maxTransitions = transitions;

        for (int i = 0; i < transitions; i++) {
            queues[i] = new TransitionSemaphore();
        }
    }

    /**
     * Intenta adquirir el permiso del semáforo correspondiente a la cola de espera
     * de la transición indicada. Sin embargo, el semáforo por defecto de cada una
     * de las
     * colas de espera tienen cero permisos. Por lo tanto, entran en la cola de
     * espera.
     * 
     * @param transition índice de la transición correspondiente.
     */
    public void acquire(int transition) {
        if (isValid(transition)) {
            queues[transition].acquire();
        }
    }

    /**
     * Getter del array de booleanos que indica cuáles transiciones tienen
     * hilos esperando.
     * 
     * @return El array booleano de transición con hilos esperando.
     */
    public boolean[] getWaitingThreadsVector() {
        boolean[] auxWaitingVector = new boolean[maxTransitions];

        for (int i = 0; i < maxTransitions; i++) {
            auxWaitingVector[i] = queues[i].hasWaitingThreads();
        }

        return auxWaitingVector;
    }

    /**
     * Despierta a los hilos que se encuentran esperando el permiso del semáforo
     * correspondiente a la cola de espera de la transición indicada.
     * 
     * @param transition índice de la transición correspondiente.
     */
    public void release(int transition) {
        if (isValid(transition)) {
            queues[transition].release();
        }
    }

    /**
     * Función auxiliar para determinar que el valor del índice de la transición
     * sea válido. Es decir, que se encuentre dentro del rango correspondiente.
     * 
     * @param t índice de la transición.
     * @return True si se encuentra del rango. De lo contrario, devuelve False.
     */
    private boolean isValid(int t) {
        return t > 0 && t < maxTransitions;
    }
}
