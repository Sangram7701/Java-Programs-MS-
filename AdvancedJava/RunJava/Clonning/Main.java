//Simple Cloning (Manual Copying)

class Person {
    String name;
    Person(String name) {
        this.name = name;
    }
}

public class Main {
    public static void main(String[] args) {
        Person p1 = new Person("Raj");
        Person p2 = new Person(p1.name); // simple manual copy

        p2.name = "Aman"; // change in p2

        System.out.println(p1.name); // Raj
        System.out.println(p2.name); // Aman

    }
}

/*Program Flow 

p1 object bana jisme name = "Raj".

p2 object manually banaya using p1.name.

p2.name ko change kiya → p1 unaffected.

Dono objects independent hain, lekin ye sirf surface level fields ke liye work karta hai (no nested reference objects).  */