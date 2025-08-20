import java.lang.reflect.*;
import java.awt.*;

class SampleMethods {
    public static void printMethods(Object o) {
        Class c = o.getClass();
        Method m[] = c.getMethods();
        
        for(int i = 0; i < m.length; i++) {
            System.out.print(m[i].getReturnType().getName());
            System.out.print(" " + m[i].getName());
            System.out.print("(");
            
            Class type[] = m[i].getParameterTypes();
            for(int k = 0; k < type.length; k++) {
                System.out.print(type[k].getName());
                if(k < type.length - 1) {
                    System.out.print(",");
                }
            }
            
            System.out.print(")");
            System.out.println();
        }
    }

    public static void main(String s[]) {
        String t = new String("ss");
        printMethods(t);
    }
}

/*Program Flow Explanation:
Execution Starts: The program begins execution from the main method.

Object Creation:

A new String object t is created with the value "ss".

Method Invocation:

The printMethods(t) method is called, passing the String object t as an argument.

Inside printMethods:

o.getClass(): Gets the Class object that represents the runtime class of the object o (which is java.lang.String in this case).

c.getMethods(): Retrieves an array of Method objects representing all the public methods of the String class, including those inherited from superclasses.

Method Information Loop:

For each method in the array:

getReturnType().getName(): Gets the return type of the method (e.g., "int", "String", "void")

getName(): Gets the method name (e.g., "length", "charAt")

getParameterTypes(): Gets an array of Class objects representing the parameter types

The loop prints each parameter type, separated by commas

Output Format:

The output for each method is formatted as: returnType methodName(parameterType1,parameterType2,...)

For example: int length() or char charAt(int)

Completion:

After all methods are processed, the program terminates.

Key Points:
This program uses Java Reflection to inspect the methods of a class at runtime.

It shows all public methods available for the String class, including:

String's own methods

Methods inherited from Object class (like toString(), hashCode())

Methods from any implemented interfaces

The output will be quite lengthy as String has many methods.

Example Output (partial):
text
int length()
boolean isEmpty()
char charAt(int)
int codePointAt(int)
...
boolean equals(Object)
String toString()
int hashCode()
...
This program is useful for examining the structure of a class dynamically at runtime, which is a powerful feature of Java Reflection API.

*/