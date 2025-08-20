// Shared.java
class Shared {
    int flag = 0;
    int data = 0;

    synchronized public void submit() {
        flag = 1;
        try {
            Thread.sleep(1000); // simulate some processing delay
        } catch (Exception e) {
            e.printStackTrace();
        }
        data = 10;
        System.out.println("Value submitted");
        notify(); // Notify any waiting thread
    }

    synchronized int withdraw() {
        if (flag == 0) {
            try {
                System.out.println("Sending into wait block");
                wait(); // Wait until notified
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return data;
    }
}

// Thread1.java
class Thread1 extends Thread {
    Shared s;
    String name;

    Thread1(Shared s, String name) {
        this.s = s;
        this.name = name;
        start(); // Start thread upon creation
    }

    public void run() {
        int val = s.withdraw();
        System.out.println(name + " withdrew: " + val);
    }
}

// Thread2.java
class Thread2 extends Thread {
    Shared s;
    String name;

    Thread2(Shared s, String name) {
        this.s = s;
        this.name = name;
        start(); // Start thread upon creation
    }

    public void run() {
        s.submit();
        System.out.println(name + " submitted the value.");
    }
}

// RunSync.java
public class RunSync2 {
    public static void main(String[] args) {
        Shared st = new Shared();

        Thread1 t1 = new Thread1(st, "one");
        Thread2 t2 = new Thread2(st, "two");
    }
}
