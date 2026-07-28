package main.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomPolicy implements PolicyInterface {
    private final Random random = new Random();

    /**
     * Crea una lista con los elementos del array booleano m con el valor True y
     * toma
     * uno de forma aleatoria. En caso que lista este vacía, devuelve -1.
     * 
     * @param m Vector booleano que indica cuales transiciones tienen hilos
     *          esperando
     *          para disparar y a su vez cumplen con las condiciones de
     *          sensibilizado.
     * @return Índice de la transición seleccionada para ser disparada.
     */
    @Override
    public int decide(boolean[] m) {
        List<Integer> candidates = new ArrayList<>();
        for (int i = 0; i < m.length; i++) {
            if (m[i]) {
                candidates.add(i);
            }
        }

        if (candidates.isEmpty())
            return -1;

        int draw = random.nextInt(candidates.size());

        int choice = candidates.get(draw);

        printDecision("Random", choice);
        return choice;
    }
}
