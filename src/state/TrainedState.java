package state;

import model.NeuralNetwork;

public class TrainedState implements NeuralNetworkState {
    private NeuralNetwork network;

    public TrainedState(NeuralNetwork network) {
        this.network = network;
    }

    @Override
    public void train() {
        System.out.println("Already trained. Re-training...");
        network.setState(new TrainingState(network));
        network.train();
    }

    @Override
    public void fit() {
        System.out.println("Already fitted and trained.");
    }

    @Override
    public double[] predict(double[] input) {
        return network.calculatePrediction(input);
    }

    @Override
    public String getName() {
        return "Trained";
    }
}
