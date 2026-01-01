package adapter;

import strategy.ActivationFunction;

public class ActivationAdapter implements ActivationFunction {
    private OldActivationFunction oldFunction;

    public ActivationAdapter(OldActivationFunction oldFunction) {
        this.oldFunction = oldFunction;
    }

    @Override
    public double calculate(double x) {
        return oldFunction.compute(x);
    }
}
