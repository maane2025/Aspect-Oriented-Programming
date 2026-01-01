package model;

import strategy.ActivationFunction;
import java.util.ArrayList;
import java.util.List;

public class Neuron {
    private ActivationFunction activationFunction;
    private List<Connection> inputConnections = new ArrayList<>();
    private double lastOutput;

    public Neuron(ActivationFunction activationFunction) {
        this.activationFunction = activationFunction;
    }

    public void addInputConnection(Connection connection) {
        inputConnections.add(connection);
    }

    public double activate(double[] inputs) {
        // If it's an input neuron, inputs might be passed directly
        // Otherwise, it sums from inputConnections
        double sum = 0;
        if (inputConnections.isEmpty() && inputs != null && inputs.length > 0) {
            sum = inputs[0]; // Simplified for input layer
        } else {
            for (Connection conn : inputConnections) {
                sum += conn.getSource().getLastOutput() * conn.getWeight();
            }
        }
        lastOutput = activationFunction.calculate(sum);
        return lastOutput;
    }

    public double getLastOutput() {
        return lastOutput;
    }

    public void setLastOutput(double output) {
        this.lastOutput = output;
    }
}
