package aspects;

public class SecurityAspect {
    public void checkSecurity(String methodName) {
        System.out.println("[SecurityAspect] Checking permissions for " + methodName + "...");
        // Logic to check if user has rights
    }
}
