package main;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class TransitionSemaphore {
    private final Semaphore fairSemaphore;
    private final List<String> waitingThreadsList;

    /**
     * Constructor de la Cola de espera de cada transición.
     * <p>
     * Inicializa la cola de espera. Para que los hilos entrantes esperen, se
     * establece un semáforo con cero permisos. Por lo tanto, cada vez que un hilo
     * quiera adquirir el permiso, directamente espera en la cola propia del
     * semáforo.
     * </p>
     */
    public TransitionSemaphore() {
        this.fairSemaphore = new Semaphore(0, true); // true = FIFO guarantee
        this.waitingThreadsList = new ArrayList<>();
    }

    /**
     * El hilo intenta adquirir el permiso del semáforo por lo que va directamente
     * a la cola de espera misma. Se añade el nombre del hilo a una lista. Si
     * otro hilo invoca el metodo release(), se remueve de la lista.
     */
    public void acquire() {
        try {
            String threadName = Thread.currentThread().getName();
            waitingThreadsList.add(threadName);

            this.fairSemaphore.acquire();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Thread interrupted");
        } finally {
            waitingThreadsList.remove(Thread.currentThread().getName());
        }
    }

    /**
     * Invoca el metodo release() del semáforo.
     */
    public void release() {
        this.fairSemaphore.release();
    }

    public boolean hasWaitingThreads() {
        return this.fairSemaphore.hasQueuedThreads();
    }

    public String getWaitingThreadsList() {
        return waitingThreadsList.toString();
    }
}
