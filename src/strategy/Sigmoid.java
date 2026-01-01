package strategy;

public class Sigmoid implements ActivationFunction {
    @Override
    public double calculate(double x) {
        return 1 / (1 + Math.exp(-x));
    }
}
