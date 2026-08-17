import java.util.Random;

/**
 * Representa a un Digimon con estadísticas, tipo, evolución y daño recibido.
 * Cada instancia puede atacar, recibir daño y evolucionar de acuerdo con
 * las reglas definidas por sus atributos y por la clase {@link Evolution}.
 */
public class Digimon {
    private static final Random RNG = new Random();

    private final String name;
    private final DigimonType type;
    private final double atk;
    private final double def;
    private double dmgTaken;
    private Evolution evolution;

    /**
     * Crea un Digimon sin evolución inicial.
     *
     * @param name nombre del Digimon
     * @param type tipo elemental del Digimon
     * @param atk valor de ataque base
     * @param def valor de defensa base
     */
    public Digimon(String name, DigimonType type, double atk, double def) {
        this.name = name;
        this.type = type;
        this.atk = atk;
        this.def = def;
        this.dmgTaken = 0;
        this.evolution = null;
    }

    /**
     * Crea un Digimon con una evolución preasignada.
     *
     * @param name nombre del Digimon
     * @param type tipo elemental del Digimon
     * @param atk valor de ataque base
     * @param def valor de defensa base
     * @param evolution evolución inicial que se aplicará al Digimon
     */
    public Digimon(String name, DigimonType type, double atk, double def, Evolution evolution) {
        this.name = name;
        this.type = type;
        this.atk = atk;
        this.def = def;
        this.dmgTaken = 0;
        this.evolution = evolution;
    }

    /**
     * Obtiene el nombre visible del Digimon, incluyendo el nombre de evolución
     * si este ya fue activada en el momento de la consulta.
     *
     * @return nombre actual del Digimon
     */
    public String getName() {
        if(this.evolution == null) return this.name;

        return evolution.getEvoName().apply(name);
    }

    /**
     * Reinicia el daño acumulado por el Digimon.
     */
    public void resetDmgTaken() {
        this.dmgTaken = 0;
    }

    /**
     * Devuelve la cantidad total de daño recibido hasta el momento.
     *
     * @return daño acumulado
     */
    public double getDmgTaken() {
        return dmgTaken;
    }

    /**
     * Aplica daño recibido por parte de otro Digimon, tomando en cuenta la
     * penetración de la evolución atacante y la defensa propia.
     *
     * @param dmg cantidad de daño base que recibe
     * @param attacker Digimon que realiza el ataque
     */
    public void hurt(double dmg, Digimon attacker) {
        double pen = 0;
        if(attacker.evolution != null && attacker.evolution.getEffect() == Effect.PEN) {
            if(attacker.evolutionApplied()) pen = attacker.evolution.getFunction().apply(def);
        }

        boolean canUseEvo = this.evolution != null
                        && this.evolution.getEffect() == Effect.DEF;

        if(!canUseEvo) {
            simpleHurt(dmg, pen);
            return;
        }

        hurtWithEvo(dmg, pen);
    }

    /**
     * Aplica el daño con la lógica de defensa evolutiva, si la evolución activa
     * permite reducir el daño recibido.
     *
     * @param dmg daño base a recibir
     * @param pen valor de penetración que ignora defensa
     */
    private void hurtWithEvo(double dmg, double pen) {
        if(!evolutionApplied()) {
            simpleHurt(dmg, pen);
            return;
        }

        double finalDef = this.evolution.getFunction().apply(this.def) - pen >= 1
                ? this.evolution.getFunction().apply(this.def) - pen
                : 1;
        this.dmgTaken += dmg / (finalDef/10);
    }

    /**
     * Aplica el daño sin ninguna evolución especial de defensa.
     *
     * @param dmg daño base a recibir
     * @param pen valor de penetración que ignora defensa
     */
    private void simpleHurt(double dmg, double pen) {
        double finalDef = def-pen >= 1 ? def-pen : 1;
        this.dmgTaken += dmg / (finalDef/10);
    }

    /**
     * Ejecuta un ataque contra otro Digimon, usando la evolución de ataque si
     * esta está activa y aplica el modificador por tipo.
     *
     * @param defender Digimon que recibirá el ataque
     */
    public void attack(Digimon defender) {
        boolean canUseEvo = this.evolution != null
                        && this.evolution.getEffect() == Effect.ATK;

        if(!canUseEvo) {
            simpleAttack(defender);
            return;
        }

        attackWithEvo(defender);
    }

    /**
     * Realiza un ataque con la evolución de ataque activa, si la activación de
     * la evolución ocurre en ese intento.
     *
     * @param defender Digimon que recibirá el ataque
     */
    private void attackWithEvo(Digimon defender) {
        if(!evolutionApplied()) {
            simpleAttack(defender);
            return;
        }

        double finalAtk = this.evolution.getFunction().apply(this.atk) + getTypeModifier(defender);
        defender.hurt(finalAtk, this);
    }

    /**
     * Ejecuta un ataque básico sin activar ninguna evolución.
     *
     * @param defender Digimon que recibirá el ataque
     */
    private void simpleAttack(Digimon defender) {
        defender.hurt(this.atk + getTypeModifier(defender), this);
    }

    /**
     * Asigna una evolución al Digimon si todavía no tiene una activa.
     *
     * @param evolution nueva evolución a aplicar
     * @return {@code true} si la evolución se asignó correctamente; {@code false}
     *         si ya existía una evolución previa
     */
    public boolean evolve(Evolution evolution) {
        if(this.evolution != null) return false;

        this.evolution = evolution;
        return true;
    }

    /**
     * Determina si la evolución actual se activa según la probabilidad definida
     * por su configuración.
     *
     * @return {@code true} si la evolución se activa en este momento
     */
    private boolean evolutionApplied() {
        int num = RNG.nextInt(101);

        return num <= evolution.getActivationChance();
    }

    /**
     * Calcula el modificador de daño por ventaja o desventaja de tipos entre
     * este Digimon y el otro.
     *
     * @param other Digimon contra el cual se compara el tipo
     * @return valor del modificador de tipo
     */
    private double getTypeModifier(Digimon other) {
        double mod = 0;

        for (DigimonType otherT : other.type.getVulnerabilities()) {
            if (otherT == this.type) mod += 20;
        }

        for (DigimonType thisT : this.type.getVulnerabilities()) {
            if (thisT == other.type) mod -= 10;
        }

        return mod;
    }

    /**
     * Devuelve una representación legible del Digimon con nombre, tipo,
     * estadísticas y evolución actual.
     *
     * @return cadena descriptiva del Digimon
     */
    @Override
    public String toString() {
        String format = "%s [%s] ATK:%.1f DEF:%.1f %s";
        return String.format(
                format,
                getName(), type, atk, def,
                evolution != null ? "("+evolution+")" : ""
                );
    }
}
