package state;

import model.NeuralNetwork;

public class ConstructionState implements NeuralNetworkState {
    private NeuralNetwork network;

    public ConstructionState(NeuralNetwork network) {
        this.network = network;
    }

    @Override
    public void train() {
        System.out.println("Cannot train in Construction state. Call fit() first.");
    }

    @Override
    public void fit() {
        network.performFit();
    }

    @Override
    public double[] predict(double[] input) {
        throw new IllegalStateException("Cannot predict in Construction state.");
    }

    @Override
    public String getName() {
        return "Construction";
    }
}
