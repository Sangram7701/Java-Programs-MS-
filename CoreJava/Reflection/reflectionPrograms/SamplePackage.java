import java.lang.reflect.*;
import java.awt.*;

class SamplePackage {
    static void printPackage(Object o) {
        Class c = o.getClass();
        Package pk = c.getPackage();
        System.out.println("Package Name: " + pk.getName());
    }

    public static void main(String[] args) {
        String t = new String("ss");
        printPackage(t);
        
        // Additional test with other objects
        Integer i = 42;
        printPackage(i);
        
        Point p = new Point(10, 20);
        printPackage(p);
    }
}



/*Is class ke andar ek static method hai: printPackage(Object o)

🔧 Method: printPackage(Object o)

Step 1: Class c = o.getClass();

Is line se hum us object o ki class ka reference le rahe hain.

Java mein har object ke paas ek getClass() method hota hai jo uska runtime class return karta hai.

Step 2: Package pk = c.getPackage();

Yahan se hum us class ka package nikal rahe hain.

Step 3: System.out.println("Package Name: " + pk.getName());

Ab hum us package ka naam print kar rahe hain.

🧪 main() Method:

Line 1: String t = new String("ss");

Ek String object create kiya gaya hai.

printPackage(t); call karne se java.lang package print hoga.

Line 2: Integer i = 42;

Ek Integer object create kiya hai (autoboxing ka use hua hai).

printPackage(i); se bhi java.lang package print hoga.

Line 3: Point p = new Point(10, 20);

Yeh java.awt package ka class hai.

Iska package print hoga: java.awt  */