import java.lang.reflect.*;

public class DynamicMethodExecutor {

    public static void main(String[] args) {
        try {
            // ── Step a: Load the class dynamically ───────────────────────
            Class<?> clazz = Class.forName("MathOperations");
            System.out.println("Loaded class: " + clazz.getSimpleName());

            // ── Step b: Create an instance ───────────────────────────────
            Object instance = clazz.getDeclaredConstructor().newInstance();
            System.out.println("Created instance: " + instance.getClass().getSimpleName());
            System.out.println();

            // ── Step c: Invoke add(int, int) ─────────────────────────────
            Method addMethod = clazz.getMethod("add", int.class, int.class);

            Object addResult = addMethod.invoke(instance, 10, 5);
            System.out.println("Invoking: add(10, 5)");
            System.out.println("Result:   " + addResult);
            System.out.println();

            Method multiplyMethod = clazz.getMethod("multiply", int.class, int.class);
            Object multiplyResult = multiplyMethod.invoke(instance, 10, 5);
            System.out.println("Invoking: multiply(10, 5)");
            System.out.println("Result:   " + multiplyResult);

        } catch (ClassNotFoundException e) {
            // Thrown if "MathOperations" cannot be found on the classpath
            System.out.println("ERROR: Class not found — " + e.getMessage());

        } catch (NoSuchMethodException e) {
            // Thrown if the method name or parameter types don't match
            System.out.println("ERROR: Method not found — " + e.getMessage());

        } catch (InvocationTargetException e) {
            // Thrown if the method itself throws an exception during invoke()
            System.out.println("ERROR: Method threw an exception — "
                + e.getCause().getMessage());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}