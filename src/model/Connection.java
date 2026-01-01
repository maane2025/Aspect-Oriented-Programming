package model;

public class Connection {
    private double weight;
    private Neuron source;
    private Neuron destination;

    public Connection(Neuron source, Neuron destination, double weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public Neuron getSource() {
        return source;
    }

    public Neuron getDestination() {
        return destination;
    }
}
