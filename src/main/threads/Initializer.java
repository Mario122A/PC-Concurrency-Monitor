package main.threads;

import main.GestorDeMonitor;
import main.model.Segment;

import java.util.List;

public class Initializer {
    private final GestorDeMonitor monitor;
    private final Segment[] segments;

    /**
     * Inicializa el objeto encargado de inicializar todos los hilos de la clase
     * Shooter.
     * Para ello, requiere conocer el monitor de concurrencia y el array de
     * segmentos
     * que conforman a la red de Petri.
     * 
     * @param monitor  Monitor de concurrencia de la red de Petri.
     * @param segments Array de objetos de la clase Segment.
     */
    public Initializer(GestorDeMonitor monitor, Segment[] segments) {
        this.monitor = monitor;
        this.segments = segments;
    }

    /**
     * Se encarga de inializar cada hilo de la clase Shooter usando el patron de
     * diseño
     * Factory.
     */
    public void start() {
        List<Thread> shooters = ShooterFactory.createShooters(monitor, segments);

        for (Thread shooter : shooters) {
            shooter.start();
        }
    }
}