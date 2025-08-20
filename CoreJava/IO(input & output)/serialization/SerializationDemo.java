import java.io.*;

// Define emp class with Serializable interface
class emp implements Serializable {
    String name;
    int age;
    int a, b, z;

    // Constructor for emp class
    public emp(String name, int age, int a, int b, int z) {
        this.name = name;
        this.age = age;
        this.a = a;
        this.b = b;
        this.z = z;
    }
}

// Main class for serialization and deserialization demo
public class SerializationDemo {
    // Inner class for MyClient2 to serialize two emp objects
    static class MyClient2 {
        ObjectOutputStream dout;

        public MyClient2() {
            try {
                // Creating two emp objects
                emp e1 = new emp("appsquadz noida", 10, 5, 20, 100);
                emp e2 = new emp("lalit", 13, 5, 20, 100);
                // Initializing ObjectOutputStream to write to file
                dout = new ObjectOutputStream(new FileOutputStream("appsquadz4.txt"));
                // Writing objects to file
                dout.writeObject(e1);
                dout.writeObject(e2);
                // Flushing the stream to ensure data is written
                dout.flush();
                System.out.println("Objects serialized successfully!");
            } catch (Exception e) {
                System.out.println("Serialization Error: " + e);
            }
        }
    }

    // Inner class for MyServer1 to deserialize two emp objects
    static class MyServer1 {
        ObjectInputStream dis;

        public MyServer1() {
            try {
                // Initializing ObjectInputStream to read from file
                dis = new ObjectInputStream(new FileInputStream("appsquadz4.txt"));
                // Reading first object
                emp z = (emp) dis.readObject();
                // Reading second object
                emp z1 = (emp) dis.readObject();
                // Printing details of first object
                System.out.println("First Object - name=" + z.name + ", age=" + z.age);
                // Printing details of second object
                System.out.println("Second Object - name=" + z1.name + ", age=" + z1.age);
            } catch (Exception e) {
                System.out.println("Deserialization Error: " + e);
            }
        }
    }

    // Inner class for MyServer to deserialize and print all fields
    static class MyServer {
        ObjectInputStream dis;

        public MyServer() {
            try {
                // Initializing ObjectInputStream to read from file
                dis = new ObjectInputStream(new FileInputStream("appsquadz3"));
                // Reading object from file
                emp z = (emp) dis.readObject();
                // Printing all fields of the object
                System.out.println("name=" + z.name);
                System.out.println("age=" + z.age);
                System.out.println("a=" + z.a);
                System.out.println("b=" + z.b);
                System.out.println("z=" + z.z);
            } catch (Exception e) {
                System.out.println("Error: " + e);
            }
        }
    }

    // Main method to run all parts
    public static void main(String[] args) {
        // Running MyClient2 to serialize objects
        new MyClient2();

        // Running MyServer1 to deserialize and print basic fields
        new MyServer1();

        // Running MyServer to deserialize and print all fields (assuming appsquadz3 file exists)
        new MyServer();
    }
}