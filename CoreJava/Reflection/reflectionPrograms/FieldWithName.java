import java.lang.reflect.Field;

public class FieldWithName {

    public static void main(String[] argv) throws Exception {
        Temp t = new Temp();
        Class cls = t.getClass();
        t.show();

        // Reflection ka use karke private final field 'x' ko access kar rahe hain
        Field field = cls.getDeclaredField("x");
        field.setAccessible(true); // private field ko accessible banaya

        System.out.println(field);             // Field ka reference print karega
        System.out.println(field.get(t));      // Field ka current value print karega (1000)
        field.set(t, 40);                      // Field ka value change kar rahe hain (x = 40)

        System.out.println(field.get(t));      // New value print karega (40)
        t.show();                              // Method call karega jisme x print ho raha hai
    }
}

class Temp {
    private final int x = 1000;

    void show() {
        System.out.println(x);
    }
}


/* Program Explanation (Hinglish):
Class Temp ke andar ek private final field x = 1000 hai.

Method show() sirf x ko print karta hai.

main() method ke andar:

Object t banaya gaya Temp class ka.

Reflection ka use karke:

Private field x ko access kiya gaya.

setAccessible(true) se us field ko modify karne layak banaya gaya.

Us field ka value read kiya aur fir change bhi kiya (x = 40).

Output mein aapko pehle 1000 dikhega aur baad mein 40, agar JVM ne final field ko modify karne diya.   */

