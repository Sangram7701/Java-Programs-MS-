import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class ReflectApp {
    public static void main(String args[]) {
        if (args.length == 0) {
            System.out.println("Please provide a class name as a command-line argument.");
            System.out.println("Usage: java ReflectApp java.lang.String");
            System.exit(0);
        }

        String parm = args[0];
        Class<?> className = null;

        try {
            className = Class.forName(parm);
        } catch (ClassNotFoundException ex) {
            System.out.println("Not a valid class or interface.");
            System.exit(0);
        }

        describeClassOrInterface(className, parm);
    }

    static void describeClassOrInterface(Class<?> className, String name) {
        displayModifiers(className.getModifiers());
        displayFields(className.getDeclaredFields());
        displayMethods(className.getDeclaredMethods());

        if (className.isInterface()) {
            System.out.println("Interface: " + name);
        } else {
            System.out.println("Class: " + name);
            displayInterfaces(className.getInterfaces());
            displayConstructors(className.getDeclaredConstructors());
        }
    }

    static void displayModifiers(int m) {
        System.out.println("Modifiers: " + Modifier.toString(m));
    }

    static void displayInterfaces(Class<?>[] interfaces) {
        if (interfaces.length > 0) {
            System.out.println("Interfaces:");
            for (Class<?> iface : interfaces) {
                System.out.println("  " + iface.getName());
            }
        }
    }

    static void displayFields(Field[] fields) {
        if (fields.length > 0) {
            System.out.println("Fields:");
            for (Field field : fields) {
                System.out.println("  " + field.toString());
            }
        }
    }

    static void displayConstructors(Constructor<?>[] constructors) {
        if (constructors.length > 0) {
            System.out.println("Constructors:");
            for (Constructor<?> constructor : constructors) {
                System.out.println("  " + constructor.toString());
            }
        }
    }

    static void displayMethods(Method[] methods) {
        if (methods.length > 0) {
            System.out.println("Methods:");
            for (Method method : methods) {
                System.out.println("  " + method.toString());
            }
        }
    }
}
