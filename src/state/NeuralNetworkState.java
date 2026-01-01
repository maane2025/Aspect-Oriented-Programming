package state;

public interface NeuralNetworkState {
    void train();
    void fit();
    double[] predict(double[] input);
    String getName();
}
