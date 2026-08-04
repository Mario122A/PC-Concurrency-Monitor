package main.policy;

public class PolicyFactory {
    /**
     * Se encarga de inicializar la política elegida para ser implementada en la red
     * de Petri.
     * En caso que no se selecciona ni una, por defecto, se establece la política
     * Random.
     * 
     * @param type       Nombre de la política seleccionada.
     * @param priorities Array de los valores de prioridad de cada transición.
     * @return La política seleccionada.
     */
    public static PolicyInterface createPolicy(String type, int[] priorities) {
        switch (type.toUpperCase()) {
            case "PRIORITY":
                if (priorities == null) {
                    throw new IllegalArgumentException("Priority policy needs a valid array!");
                }
                return new PriorityPolicy(priorities);
            case "RANDOM":
                return new RandomPolicy();
            default:
                System.out.println("Unknown policy '" + type + "'. Defaulting to Random.");
                return new RandomPolicy();
        }
    }
}
