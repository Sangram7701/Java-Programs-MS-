import java.lang.reflect.Constructor;

class Temp {
    private Temp() {
        System.out.println("Default constructor");
    }

    void show() {
        System.out.println("show");
    }

    private Temp(int x) {
        System.out.println(x + " via parameter Constructor");
    }
}

class PrivateConstructor {
    public static void main(String[] args) {
        try {
            // Default private constructor access via reflection
            Class cl = Temp.class;
            Constructor c = cl.getDeclaredConstructor();
            c.setAccessible(true); // allow access to private constructor
            Temp t1 = (Temp) c.newInstance();
            t1.show();

            // Parameterized private constructor access
            Constructor cl1 = cl.getDeclaredConstructor(int.class);
            cl1.setAccessible(true);
            Temp t2 = (Temp) cl1.newInstance(10);
            t2.show();
        } catch (Exception e) {
        }
    }
}

/*Program Flow (5–7 lines in Hinglish):

Temp class ke paas do private constructors hain – ek default aur ek parameterized.

Normally, private constructor se object nahi ban sakta, lekin reflection ka use karke banaya gaya.

Class cl = Temp.class se class ka metadata liya gaya.

getDeclaredConstructor() method se default constructor aur parameterized constructor fetch kiya gaya.

setAccessible(true) use karke private access ko allow kiya gaya.

newInstance() se object create hua aur constructor execute hua.

Output mein dono constructors ka message aur show() method ka output dikhega.   */
