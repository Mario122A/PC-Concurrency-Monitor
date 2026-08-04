package main.threads;

import main.GestorDeMonitor;
import main.model.Segment;

import java.util.List;

public class Initializer {
    /**
     * Inicializa cada hilo de la clase Shooter usando el patron de diseño
     * Factory.
     */
    public static void start(GestorDeMonitor monitor, Segment[] segments) {
        List<Thread> shooters = ShooterFactory.createShooters(monitor, segments);

        for (Thread shooter : shooters) {
            shooter.start();
        }
    }
}