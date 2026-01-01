import model.*;
import strategy.*;
import adapter.*;
import observer.*;
import state.*;
import aspects.*;

public class Main {
    public static void main(String[] args) {
        LoggingAspect logger = new LoggingAspect();
        SecurityAspect security = new SecurityAspect();

        logger.logBefore("Validation Test Suite");
        security.checkSecurity("Validation Test Suite");

        System.out.println("=== TEST 1: STRATEGY & ADAPTER PATTERNS ===");
        ActivationFunction sigmoid = new Sigmoid();
        ActivationFunction identity = new Identity();
        ActivationFunction legacyAdapter = new ActivationAdapter(new LegacyReLU());
        
        System.out.println("Sigmoid(0): " + sigmoid.calculate(0)); // 0.5
        System.out.println("Identity(5): " + identity.calculate(5)); // 5.0
        System.out.println("Adapted ReLU(-5): " + legacyAdapter.calculate(-5)); // 0.0
        System.out.println("Adapted ReLU(5): " + legacyAdapter.calculate(5)); // 5.0

        System.out.println("\n=== TEST 2: OBSERVER PATTERN ===");
        NeuralNetwork network = new NeuralNetwork();
        Dashboard dashboard = new Dashboard();
        network.addObserver(dashboard); // Dashboard sera notifié des changements d'état

        System.out.println("\n=== TEST 3: STATE PATTERN (Workflow) ===");
        System.out.println("Etat actuel: " + network.getState().getName());
        
        try {
            System.out.println("Tentative de predict() en mode Construction...");
            network.predict(new double[]{1, 2});
        } catch (IllegalStateException e) {
            System.out.println("Succès: Blocage predict() - " + e.getMessage());
        }

        System.out.println("\nAppel de fit()...");
        network.fit(); // Construction -> Training
        
        try {
            System.out.println("Tentative de predict() en mode Training...");
            network.predict(new double[]{1, 2});
        } catch (IllegalStateException e) {
            System.out.println("Succès: Blocage predict() - " + e.getMessage());
        }

        System.out.println("\nAppel de train()...");
        network.train(); // Training -> Trained

        System.out.println("\nAppel de predict() en mode Trained...");
        double[] output = network.predict(new double[]{0.5, 0.8});
        System.out.println("Résultat de la prédiction: [" + output[0] + ", " + output[1] + "]");

        System.out.println("\n=== TEST 4: AMÉLIORATION (Factory Pattern) ===");
        Layer hiddenLayer = LayerFactory.createLayer(Layer.Type.HIDDEN, 5, sigmoid);
        System.out.println("Couche créée via Factory avec " + hiddenLayer.getNeurons().size() + " neurones.");

        logger.logAfter("Validation Test Suite");
    }
}
