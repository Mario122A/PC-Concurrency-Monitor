package main;

import main.model.Segment;
import main.net.PetriNet;
import main.policy.PolicyInterface;
import main.threads.Initializer;
import main.policy.PolicyFactory;

import java.util.Scanner;

public class Main {
        private static final long[] ALPHA = {
                        0, 80, 0, 80, 80, 0, 80, 0, 80, 80, 80, 0
        };
        private static final long[] BETA = {
                        Long.MAX_VALUE, Long.MAX_VALUE, Long.MAX_VALUE, Long.MAX_VALUE,
                        Long.MAX_VALUE, Long.MAX_VALUE, Long.MAX_VALUE, Long.MAX_VALUE,
                        Long.MAX_VALUE, Long.MAX_VALUE, Long.MAX_VALUE, Long.MAX_VALUE,
        };
        private static final int[] INITIAL_MARKING = new int[] {
                        3, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0
        };
        private static final Segment[] SEGMENTS = new Segment[] {
                        new Segment("S1", new int[] { 0, 1 }, 3),
                        new Segment("S2", new int[] { 2, 3, 4 }, 1),
                        new Segment("S3", new int[] { 5, 6 }, 1),
                        new Segment("S4", new int[] { 7, 8, 9, 10 }, 1),
                        new Segment("S5", new int[] { 11 }, 1)
        };
        private static final int[][] INCIDENCE_MATRIX = {
                        // T0 T1 T2 T3 T4 T5 T6 T7 T8 T9 T10 T11
                        { -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 }, // P0
                        { 1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 }, // P1
                        { -1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 }, // P2
                        { 0, 1, -1, 0, 0, -1, 0, -1, 0, 0, 0, 0 }, // P3
                        { 0, 0, 1, -1, 0, 0, 0, 0, 0, 0, 0, 0 }, // P4
                        { 0, 0, 0, 1, -1, 0, 0, 0, 0, 0, 0, 0 }, // P5
                        { 0, 0, -1, 0, 1, -1, 1, -1, 0, 0, 1, 0 }, // P6
                        { 0, 0, 0, 0, 0, 1, -1, 0, 0, 0, 0, 0 }, // P7
                        { 0, 0, 0, 0, 0, 0, 0, 1, -1, 0, 0, 0 }, // P8
                        { 0, 0, 0, 0, 0, 0, 0, 0, 1, -1, 0, 0 }, // P9
                        { 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, -1, 0 }, // P10
                        { 0, 0, 0, 0, 1, 0, 1, 0, 0, 0, 1, -1 }, // P11

        };
        /**
         * Vector de prioridades de la red de Petri. Indica cuales transiciones tienen
         * mayor
         * prioridad al momento de un conflicto.
         */
        private static final int[] PRIORITY_VECTOR = new int[] {
                        0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0
        };

        public static void main(String[] args) {
                String selectPolicy;

                try (Scanner scanner = new Scanner(System.in)) {
                        System.out.println("Ingrese la política a implementar (PRIORITY o RANDOM): ");
                        selectPolicy = scanner.nextLine();
                }

                PolicyInterface policy = PolicyFactory.createPolicy(selectPolicy, PRIORITY_VECTOR);

                PetriNet petriNet = new PetriNet(INITIAL_MARKING, INCIDENCE_MATRIX, ALPHA, BETA);
                GestorDeMonitor monitor = new GestorDeMonitor(petriNet, policy);

                Initializer initializer = new Initializer(monitor, SEGMENTS);
                initializer.start();
        }
}