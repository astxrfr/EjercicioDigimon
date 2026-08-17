import java.util.function.UnaryOperator;

/**
 * Representa una evolución dentro del sistema de Digimon.
 * Cada evolución cuenta con un nombre, un efecto asociado,
 * una función matemática y la probabilidad de activación.
 */
public class Evolution {
    private String evoName;
    private UnaryOperator<Double> function;
    private int activationChance;
    private Effect effect;

    /**
     * Crea una nueva evolución con los datos proporcionados.
     *
     * @param evoName el nombre asignado a la evolución
     * @param effect el efecto asociado a la evolución
     * @param function la función de transformación que define el comportamiento de la evolución.
     *                 La transformación se aplica según el tipo de efecto de la evolución
     * @param activationChance la probabilidad en porcentaje de activación de esta evolución
     */
    public Evolution(String evoName, Effect effect, UnaryOperator<Double> function, int activationChance) {
        this.evoName = evoName;
        this.function = function;
        this.activationChance = activationChance;
        this.effect = effect;
    }

    /**
     * Devuelve una función que concatena un nombre dado al nombre de la evolución.
     *
     * @return un operador unario que concatena el valor recibido con el nombre de la evolución
     */
    public UnaryOperator<String> getEvoName() {
        return (name) -> evoName+name;
    }

    /**
     * Obtiene el efecto asociado a esta evolución.
     *
     * @return el efecto de la evolución
     */
    public Effect getEffect() {
        return this.effect;
    }

    /**
     * Obtiene la función asociada a esta evolución.
     *
     * @return la función de transformación de la evolución
     */
    public UnaryOperator<Double> getFunction() {
        return this.function;
    }

    /**
     * Obtiene la probabilidad de activación de esta evolución.
     *
     * @return el valor de la probabilidad de activación
     */
    public int getActivationChance() {
        return activationChance;
    }

    /**
     * Devuelve una representación textual de la evolución.
     *
     * @return un resumen de la evolución en formato de cadena
     */
    @Override
    public String toString() {
        return "Evo: "+evoName+" | Efecto: "+effect;
    }
}
