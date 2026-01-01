package strategy;

public class Identity implements ActivationFunction {
    @Override
    public double calculate(double x) {
        return x;
    }
}
