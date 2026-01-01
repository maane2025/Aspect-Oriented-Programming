package aspects;

/**
 * In a real AspectJ environment, this would use @Aspect and @Before/@After
 */
public class LoggingAspect {
    public void logBefore(String methodName) {
        System.out.println("[LoggingAspect] BEFORE: Calling method " + methodName);
    }

    public void logAfter(String methodName) {
        System.out.println("[LoggingAspect] AFTER: Completed method " + methodName);
    }
}
