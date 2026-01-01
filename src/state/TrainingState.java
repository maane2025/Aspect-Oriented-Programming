package state;

import model.NeuralNetwork;

public class TrainingState implements NeuralNetworkState {
    private NeuralNetwork network;

    public TrainingState(NeuralNetwork network) {
        this.network = network;
    }

    @Override
    public void train() {
        network.startTraining();
    }

    @Override
    public void fit() {
        System.out.println("Already in Training/Ready state.");
    }

    @Override
    public double[] predict(double[] input) {
        throw new IllegalStateException("Cannot predict while training.");
    }

    @Override
    public String getName() {
        return "Training";
    }
}
