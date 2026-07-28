package main.model;

public class EnabledVector {
    private final long[] alpha, beta, timeStamps;
    private final boolean[] structurallyEnabled;

    public EnabledVector(int numTransitions, long[] alpha, long[] beta) {
        this.alpha = alpha;
        this.beta = beta;
        this.timeStamps = new long[numTransitions];
        this.structurallyEnabled = new boolean[numTransitions];
    }

    /**
     * Se llama cada vez que el marcado de la red cambia.
     * Actualiza los relojes de las transiciones que se acaban de sensibilizar.
     */
    public void updateTimeStampAndStructure(boolean[] newStructurallyEnabled) {
        long now = System.currentTimeMillis();
        for (int i = 0; i < newStructurallyEnabled.length; i++) {
            if (newStructurallyEnabled[i] && !this.structurallyEnabled[i]) {
                timeStamps[i] = now;
            } else if (!newStructurallyEnabled[i]) {
                timeStamps[i] = 0;
            }
            this.structurallyEnabled[i] = newStructurallyEnabled[i];
        }
    }

    /**
     * Evalúa el estado temporal de una transición.
     * 
     * @return 1 si se puede disparar. 0 si falta token. >1 la cantidad de ms a
     *         dormir.
     */
    public long testWindow(int transition) {
        if (!structurallyEnabled[transition]) {
            return 0;
        }
        if (alpha[transition] == 0) {
            return 1;
        }

        long elapsed = System.currentTimeMillis() - timeStamps[transition];

        if (elapsed < alpha[transition]) {
            return alpha[transition] - elapsed; // Faltan ms para abrir la ventana (Sleep)
        } else if (elapsed <= beta[transition]) {
            return 1;
        }
        return 0; // se desensibilizó la transición porque se pasó del beta (eso nunca va a
                  // suceder)
    }

    /**
     * Devuelve el vector de sensibilizadas considerando tanto tokens como tiempo
     * (para el Monitor)
     */
    public boolean[] getEnabledWithTime() {
        boolean[] auxTimeVector = new boolean[alpha.length];
        for (int i = 0; i < alpha.length; i++) {
            auxTimeVector[i] = (testWindow(i) == 1);
        }
        return auxTimeVector;
    }
}
