package observer;

public class Dashboard implements StateObserver {
    @Override
    public void update(String stateName) {
        System.out.println("[Dashboard] Neural Network state changed to: " + stateName);
        displayStats(stateName);
    }

    private void displayStats(String stateName) {
        System.out.println("[Dashboard] Displaying statistics for " + stateName + " state...");
    }
}
