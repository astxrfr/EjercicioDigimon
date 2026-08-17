import java.util.function.UnaryOperator;

public class AttackEvolution implements Evolution {
    private String evoName;
    private double multiplier;
    private int activationChance;
    private Effect effect;

    public AttackEvolution(String evoName, double multiplier, int activationChance, Effect effect) {
        this.evoName = evoName;
        this.multiplier = multiplier;
        this.activationChance = activationChance;
        this.effect = effect;
    }

    @Override
    public UnaryOperator<String> getEvoName() {
        return (name) -> evoName+name;
    }

    @Override
    public Effect getEffect() {
        return this.effect;
    }

    @Override
    public UnaryOperator<Double> getFunction() {
        return (x) -> x*multiplier;
    }

    @Override
    public int getActivationChance() {
        return activationChance;
    }
}
