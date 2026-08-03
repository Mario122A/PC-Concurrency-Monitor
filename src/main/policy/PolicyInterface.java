package main.policy;

public interface PolicyInterface {
    /**
     * Establece la toma de decisiones dentro de la red de Petri en caso de que el
     * vector
     * booleano m tenga más de una opción de transición para disparar.
     * 
     * @param m Vector booleano que indica cuales transiciones tienen hilos
     *          esperando
     *          para disparar y a su vez cumplen con las condiciones de
     *          sensibilizado.
     * @return índice de la transición elegida. Devuelve -1 si no hay transición
     *         para elegir.
     */
    int decide(boolean[] m);

    /**
     * Imprime el resultado obtenido de la decisión tomada según la política
     * inicializada.
     * 
     * @param policyName Nombre de la política implementada en la red.
     * @param choice     índice de la transición elegida para ser disparada.
     */
    default void printDecision(String policyName, int choice) {
        if (choice != -1) {
            System.out.println("[" + policyName + "] chooses Transition T" + choice + " to fire.");
        } else {
            System.out.println("[" + policyName + "] chooses no transition to fire.");
        }
    }
}
