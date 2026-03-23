import java.lang.reflect.*;
import java.util.Scanner;

public class ClassInspectorTool {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter fully qualified class name (e.g. java.util.HashMap): ");
        String className = scanner.nextLine().trim();

        try {
            // Load the class dynamically by name — no import needed
            Class<?> clazz = Class.forName(className);

            System.out.println("\n========================================");
            System.out.println("  Inspecting: " + clazz.getSimpleName());
            System.out.println("  Full name:  " + clazz.getName());
            System.out.println("========================================");

            // ── Declared Methods ─────────────────────────────────────────
            System.out.println("\n--- Declared Methods (" +
                clazz.getDeclaredMethods().length + ") ---");
            for (Method method : clazz.getDeclaredMethods()) {
                System.out.printf("  %-30s returns: %-15s params: %d%n",
                    method.getName(),
                    method.getReturnType().getSimpleName(),
                    method.getParameterCount());
            }

            // ── Declared Fields ──────────────────────────────────────────
            System.out.println("\n--- Declared Fields (" +
                clazz.getDeclaredFields().length + ") ---");
            for (Field field : clazz.getDeclaredFields()) {
                // Modifier.toString converts the int modifier flag to a readable string
                // e.g. "private", "public static final"
                System.out.printf("  %-30s type: %-15s modifier: %s%n",
                    field.getName(),
                    field.getType().getSimpleName(),
                    Modifier.toString(field.getModifiers()));
            }

            // ── Declared Constructors ────────────────────────────────────
            System.out.println("\n--- Declared Constructors (" +
                clazz.getDeclaredConstructors().length + ") ---");
            for (Constructor<?> constructor : clazz.getDeclaredConstructors()) {
                System.out.printf("  %-30s params: %d%n",
                    constructor.getName(),
                    constructor.getParameterCount());
            }

        } catch (ClassNotFoundException e) {
            System.out.println("\nERROR: Class \"" + className + "\" not found.");
            System.out.println("Make sure you include the full package name.");
            System.out.println("Example: java.util.HashMap  (not just HashMap)");
        }

        scanner.close();
    }
}