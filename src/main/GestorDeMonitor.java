package main;

import main.policy.PolicyInterface;
import main.net.PetriNet;

import java.util.concurrent.Semaphore;

public class GestorDeMonitor implements MonitorInterface {

    private final Semaphore mutex;
    private final PetriNet petriNet;
    private final QueuesArray queueArray;
    private final PolicyInterface policy;

    private int invariantCount = 0;
    private int invariantInitCount = 0;
    private final int TRANSITION_IN = 0;
    private final int TRANSITION_OUT = 11;
    private long startTime = 0;

    private int MAX_SHOOTS_AMOUNT = 50;

    /**
     * Constructor de la clase Monitor.
     * <p>
     * Inicializa el monitor de concurrencia encargado de administrar el acceso
     * seguro
     * a la Red de Petri. Configura el cerrojo (mutex) para garantizar la exclusión
     * mutua,
     * inicializa las colas de condición (donde esperarán los hilos) y establece la
     * política de resolución de conflictos.
     * </p>
     *
     * @param petriNet La instancia de la Red de Petri que contiene el marcado
     *                 actual y la matriz de incidencia.
     * @param policy   La política de decisión (Prioridado o Aleatorio) que elegirá
     *                 qué hilo despertar
     *                 cuando múltiples transiciones queden sensibilizadas
     *                 simultáneamente.
     */
    public GestorDeMonitor(PetriNet petriNet, PolicyInterface policy) {
        this.mutex = new Semaphore(1);
        this.petriNet = petriNet;
        this.queueArray = new QueuesArray(petriNet.getNumTransitions());
        this.policy = policy;
    }

    /**
     * Intenta disparar una transición específica garantizando exclusión mutua. Debe
     * ser llamado por un
     * hilo de la clase Shooter y evalua el estado de la transición solicitada. Hay
     * 3 posibles escenarios.
     * Éxito (1): si la transición está sensibilizada y dentro de su ventana de
     * tiempo.
     * Falta de Tokens (0): si la transición no está sensibilizada, el hilo libera
     * el mutex y se va a dormir
     * a la cola correspondiente a esa transición.
     * Falta de Tiempo (>1): si la transición tiene los tokens pero aún no superó su
     * tiempo alfa.
     * 
     * @param transition Índice de la transición.
     * @return True si la transición se disparó con éxito. False si el hilo fue
     *         interrumpído durante la espera.
     */
    @Override
    public boolean fireTransition(int transition) {
        try {
            mutex.acquire(); // mutual exclusion
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }

        if (transition == TRANSITION_IN && invariantInitCount >= MAX_SHOOTS_AMOUNT) {
            mutex.release();
            return false;
        }

        if (startTime == 0)
            startTime = System.currentTimeMillis();

        boolean k = true;

        try {
            while (k) {
                long shootResult = petriNet.shoot(transition);

                if (shootResult == 1) {
                    if (transition == TRANSITION_IN) {
                        invariantInitCount++;
                    }

                    if (transition == TRANSITION_OUT) {
                        invariantCount++;
                        // Logger.Log("¡Invariante completado! Total: " + invariantCount);

                        if (invariantCount >= MAX_SHOOTS_AMOUNT) {
                            Logger.Log("T" + transition + " disparado");
                            long endTime = System.currentTimeMillis();
                            long totalTimeMs = endTime - startTime;
                            double totalTimeSeconds = totalTimeMs / 1000.0; // Lo pasamos a segundos

                            Logger.Log("========================================");
                            Logger.Log("¡Se alcanzaron los 50 invariantes!");
                            Logger.Log("Tiempo total de ejecución: " + totalTimeSeconds + " segundos.");
                            Logger.Log("========================================");

                            Logger.close();
                            // Forzamos el cierre del programa una vez mostrado el tiempo
                            System.exit(0);
                        }
                    }
                    // 1 = DISPARO EXITOSO
                    Logger.Log("T" + transition + " disparado");
                    // "Nueva marca: " + Arrays.toString(petriNet.getActualMarking()));

                    boolean[] vs = petriNet.getEnabledTransitionsVector();
                    boolean[] vc = queueArray.getWaitingThreadsVector();
                    boolean[] m = andOperation(vs, vc);

                    if (!isZero(m)) {
                        int next = policy.decide(m);
                        if (next != -1)
                            queueArray.release(next);
                    }

                    k = false;
                } else if (shootResult == 0) {
                    // 0 = FALTAN TOKENS (Ir a cola de espera)
                    mutex.release();
                    queueArray.acquire(transition);
                    mutex.acquire();
                } else {
                    // > 1 = FALTA TIEMPO (Dormir los milisegundos que indica shootResult)
                    mutex.release();
                    Thread.sleep(shootResult); // El hilo duerme sin bloquear el mutex
                    mutex.acquire();
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } finally {
            mutex.release();
        }

        return true;
    }

    /**
     * Función auxiliar para resolver una operación AND entre dos arrays de
     * booleanos.
     * 
     * @param a Primer array de booleanos.
     * @param b Segundo array de booleanos.
     * @return Resultado de la operación AND entre las dos entradas de arrays de
     *         booleanos.
     */
    private boolean[] andOperation(boolean[] a, boolean[] b) {
        boolean[] m = new boolean[a.length];

        for (int i = 0; i < a.length; i++) {
            m[i] = a[i] && b[i];
        }

        return m;
    }

    /**
     * Función auxiliar para determinar si el parámetro de array de booleanos son
     * todos falsos.
     * 
     * @param m Array de booleanos
     * @return True si m no contiene 1. False en caso contrario.
     */
    private boolean isZero(boolean[] m) {
        for (int i = 0; i < m.length; i++) {
            if (m[i])
                return false;
        }
        return true;
    }
}