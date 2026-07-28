package main;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Logger {
    private static PrintWriter writer;

    static {
        try {
            writer = new PrintWriter(new FileWriter("log.txt", false), true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Registra el mensaje junto con la Fecha y Hora y nombre del hilo encargado. Se
     * encarga
     * de guardar la información en un log.
     * 
     * @param msg Mensaje para cargar en el archivo log.txt
     */
    public static synchronized void Log(String msg) {
        String timeStamp = new SimpleDateFormat("HH:mm:ss.SSS").format(new Date());
        String threadName = Thread.currentThread().getName();

        writer.printf("[%s] [%s] %s%n", timeStamp, threadName, msg);
        System.out.printf("[%s] [%s] %s%n", timeStamp, threadName, msg);
    }

    public static void close() {
        if (writer != null)
            writer.close();
    }

}
