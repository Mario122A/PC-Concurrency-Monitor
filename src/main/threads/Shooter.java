package main.threads;

import main.GestorDeMonitor;

/**
 * Corresponde a los hilos encargados de realizar cada disparo dentro de la red
 * de Petri
 * mediante el monitor de concurrencia.
 */
public class Shooter implements Runnable {
    private GestorDeMonitor monitor;
    private int[] transitionSequence;

    /**
     * Constructor del Shooter.
     * <p>
     * Inicializa el shooter el cual requiere el monitor de concurrencia y la
     * secuencia
     * de transiciones de la cual es responsable de realizar los disparos.
     * </p>
     * 
     * @param monitor  Monitor de concurrencia de la red de Petri.
     * @param sequence Array de la secuencia de transiciones.
     */
    public Shooter(GestorDeMonitor monitor, int[] sequence) {
        this.monitor = monitor;
        this.transitionSequence = sequence;
    }

    /**
     * Mientras no sea interrumpido, intenta realizar el disparo de una determinada
     * transición mediante el monitor. Esto implica que cada disparo se realiza en
     * exclusión mutua. Si el monitor retorna falso, significa que el hilo fue
     * interrumpído y debe terminar.
     */
    @Override
    public void run() {
        boolean interrupted = false;
        while (!interrupted) {
            for (int transition : transitionSequence) {
                if (!monitor.fireTransition(transition)) {
                    interrupted = true;
                }
            }
        }
    }
}
