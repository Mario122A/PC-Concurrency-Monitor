package main.net;

import main.model.EnabledVector;
import main.tInvariant.SectionCounterFactory;
import main.tInvariant.SectionCounterInterface;
import java.util.ArrayList;

public class PetriNet {
    private final int[] actualMarking;
    private final int[][] incidenceMatrix;
    private final int numTransitions;
    private final int numPlaces;
    private final EnabledVector enabledVector;
    private final ArrayList<SectionCounterInterface> sections;

    /**
     * Constructor de la clase Red de Petri
     * <p>
     * Inicializa la Red de Petri. Para definir la red es necesario
     * que tenga el marcado inicial, la matriz de incidencia y los valores
     * de alpha y beta para las ventanas de disparo.
     * </p>
     * 
     * @param actualMarking   Marcado actual de la red.
     * @param incidenceMatrix Matriz de incidencia de la red.
     * @param alpha           Valor de alpha para cada transición.
     * @param beta            Valor de beta para cada transición.
     */
    public PetriNet(int[] actualMarking, int[][] incidenceMatrix, long[] alpha, long[] beta) {
        this.actualMarking = actualMarking;
        this.incidenceMatrix = incidenceMatrix;

        numTransitions = incidenceMatrix[0].length;
        numPlaces = incidenceMatrix.length;

        sections = new ArrayList();

        this.enabledVector = new EnabledVector(numTransitions, alpha, beta);
        this.enabledVector.updateTimeStampAndStructure(getStructurallyEnabledTransitionsVector());
    }

    /**
     *
     * @param transition
     * @return
     */
    public long shoot(int transition) {
        if(){ //return -1 si se pasa de cantidad de transiciones límite
            return -1;
        }

        long windowStatus = enabledVector.testWindow(transition);

        if (windowStatus == 1) {
            
            switch(getThreadSegmentString()){
                case "S1":
                    for(SectionCounterInterface section : sections){
                        if(section.contains("S1")){
                            section.incrementTransitionCounter();
                            break;
                        }
                        else{
                            SectionCounterInterface newSection = SectionCounterFactory.getSectionCounter(new String [] {"S1"});
                            newSection.incrementTransitionCounter();
                            sections.add(newSection);
                            break;
                        }
                    }
                    break;
                case "S5":
                    for(SectionCounterInterface section : sections){
                        if(section.contains("S5")){
                            section.incrementCompletedSectionCounter();
                        }
                    }
                    break;
            }

            for (int i = 0; i < actualMarking.length; i++) {
                actualMarking[i] += incidenceMatrix[i][transition];
            }
            // Actualizar los relojes porque el marcado cambió
            enabledVector.updateTimeStampAndStructure(getStructurallyEnabledTransitionsVector());
            return 1;
        }
        return windowStatus; // Devuelve 0 o los ms para dormir
    }

    /**
     * Getter para obtener el array de transiciones temporales sensibilizadas.
     * 
     * @return Array de las transiciones temporales sensibilizadas.
     */
    public boolean[] getEnabledTransitionsVector() {
        return enabledVector.getEnabledWithTime();
    }

    /**
     *
     * @return
     */
    private boolean[] getStructurallyEnabledTransitionsVector() {
        boolean[] auxVector = new boolean[numTransitions];
        for (int i = 0; i < numTransitions; i++) {
            auxVector[i] = isEnabled(i);
        }
        return auxVector;
    }

    /**
     * Metodo auxiliar para verificiar si una transición esta sensibilizada.
     * 
     * @param t índice de la transición.
     * @return True si la transición esta sensibilizado. En caso contrario, devuelve
     *         False.
     */
    private boolean isEnabled(int t) {
        for (int i = 0; i < numPlaces; i++) {
            if (incidenceMatrix[i][t] == -1 && actualMarking[i] == 0) {
                return false;
            }
        }
        return true;
    }

    private void checkPInvariants() {

    }

    public int getNumTokens(int place) {
        if (place >= 0 && place < numPlaces) {
            return actualMarking[place];
        }
        return -1;
    }

    public int[] getActualMarking() {
        return actualMarking;
    }

    public int getNumTransitions() {
        return numTransitions;
    }

    private String getThreadSegmentString() {
        String threadName = Thread.currentThread().getName();
        return threadName.split("-")[1];
    }

}