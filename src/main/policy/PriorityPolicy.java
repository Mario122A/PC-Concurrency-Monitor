package main.policy;

public class PriorityPolicy implements PolicyInterface {
    private final int[] priorities;

    public PriorityPolicy(int[] priorities) {
        this.priorities = priorities;
    }

    /**
     * Recorre el vector booleano m y busca el primer elemento con mayor prioridad.
     * Luego,
     * guarda el valor del índice de la transición seleccionada correspondiente y lo
     * devuelve.
     * 
     * @param m Vector booleano que indica cuales transiciones tienen hilos
     *          esperando
     *          para disparar y a su vez cumplen con las condiciones de
     *          sensibilizado.
     * @return índice de la transición seleccionada para ser disparada.
     */
    @Override
    public int decide(boolean[] m) {
        int chosen = -1;
        int maxPriority = -1;

        for (int i = 0; i < m.length; i++) {
            if (m[i]) {
                if (priorities[i] > maxPriority) {
                    maxPriority = priorities[i];
                    chosen = i;
                }
            }
        }

        printDecision("Simple Priority", chosen);
        return chosen;
    }
}
