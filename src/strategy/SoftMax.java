package strategy;

public class SoftMax implements ActivationFunction {
    @Override
    public double calculate(double x) {
        return Math.exp(x); 
    }
}
