/**
 * Representa a un tipo de Evolución aplicado sobre un Digimon.
 * <p>
 * Cada valor corresponde a una mejora diferente en batalla.
 * </p>
 */
public enum Effect {
    /** Incrementa el ataque del Digimon afectado. */
    ATK,
    /** Incrementa la defensa del Digimon afectado. */
    DEF,
    /** Incrementa la penetración; la penetración se deduce de la defensa del enemigo. */
    PEN
}
