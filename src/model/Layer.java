package model;

import java.util.ArrayList;
import java.util.List;

public class Layer {
    public enum Type { INPUT, HIDDEN, OUTPUT }
    
    private Type type;
    private List<Neuron> neurons = new ArrayList<>();

    public Layer(Type type) {
        this.type = type;
    }

    public void addNeuron(Neuron neuron) {
        neurons.add(neuron);
    }

    public List<Neuron> getNeurons() {
        return neurons;
    }

    public Type getType() {
        return type;
    }
}
