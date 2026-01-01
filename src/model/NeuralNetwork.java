package model;

import state.*;
import observer.*;
import java.util.ArrayList;
import java.util.List;

public class NeuralNetwork {
    private NeuralNetworkState state;
    private List<Layer> layers = new ArrayList<>();
    private List<StateObserver> observers = new ArrayList<>();

    public NeuralNetwork() {
        this.state = new ConstructionState(this);
    }

    public void setState(NeuralNetworkState state) {
        this.state = state;
        notifyObservers();
    }

    public NeuralNetworkState getState() {
        return state;
    }

    public void train() {
        state.train();
    }

    public void fit() {
        state.fit();
    }

    public double[] predict(double[] input) {
        return state.predict(input);
    }

    public void addObserver(StateObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers() {
        for (StateObserver observer : observers) {
            observer.update(state.getName());
        }
    }
    
    // Core logic methods used by states
    public void startTraining() {
        System.out.println("Starting training process...");
        // Simulate training
        setState(new TrainedState(this));
    }

    public void performFit() {
        System.out.println("Fitting the network...");
        // Logic to move from construction to training or trained
        setState(new TrainingState(this));
    }

    public double[] calculatePrediction(double[] input) {
        System.out.println("Calculating prediction...");
        // Actual prediction logic would go here
        return new double[]{0.1, 0.9}; // Mock output
    }
}
