package model;

import strategy.ActivationFunction;

public class LayerFactory {
    public static Layer createLayer(Layer.Type type, int neuronCount, ActivationFunction function) {
        Layer layer = new Layer(type);
        for (int i = 0; i < neuronCount; i++) {
            layer.addNeuron(new Neuron(function));
        }
        return layer;
    }
}
