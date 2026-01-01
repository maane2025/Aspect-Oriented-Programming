package adapter;

public class LegacyReLU implements OldActivationFunction {
    @Override
    public double compute(double value) {
        return Math.max(0, value);
    }
}
