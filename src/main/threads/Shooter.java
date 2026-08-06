package main.threads;

import main.GestorDeMonitor;
import main.model.Segment;

/**
 * Corresponde a los hilos encargados de realizar cada disparo dentro de la red
 * de Petri
 * mediante el monitor de concurrencia.
 */
public class Shooter implements Runnable {
    private GestorDeMonitor monitor;
    private Segment segment;

    /**
     * Constructor del Shooter.
     * <p>
     * Inicializa el shooter el cual requiere el monitor de concurrencia y la
     * secuencia
     * de transiciones de la cual es responsable de realizar los disparos.
     * </p>
     * 
     * @param monitor Monitor de concurrencia de la red de Petri.
     * @param segment Segmento al cual pertenece el shooter.
     */
    public Shooter(GestorDeMonitor monitor, Segment segment) {
        this.monitor = monitor;
        this.segment = segment;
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
            for (int transition : segment.getTransitionSequence()) {
                if (!monitor.fireTransition(transition)) {
                    interrupted = true;
                    break;
                }
            }
        }
    }
}
