package main.threads;

import main.GestorDeMonitor;
import main.model.Segment;

import java.util.ArrayList;
import java.util.List;

/**
 * Responsable de crear el número necesario de hilos de la clase Shooter
 * por segmento. Sigue el patrón de diseño Factory.
 */
public class ShooterFactory {
    /**
     * Se encarga de crear una lista de hilos de la clase Shooter y cada una
     * se le asigna el monitor y su correspondiente segmento.
     * 
     * @param monitor       Monitor de concurrencia de la Red de Petri.
     * @param segmentsArray Array de segmentos.
     * @return Lista de hilos de la clase Shooter.
     */
    public static List<Thread> createShooters(GestorDeMonitor monitor, Segment[] segmentsArray) {
        List<Thread> shooters = new ArrayList<>();
        for (Segment segment : segmentsArray) {
            for (int i = 0; i < segment.getThreadNumber(); i++) {
                shooters.add(new Thread(
                        new Shooter(monitor, segment),
                        "Thread-" + segment.getName() + "-" + i));
            }
        }
        return shooters;
    }
}
