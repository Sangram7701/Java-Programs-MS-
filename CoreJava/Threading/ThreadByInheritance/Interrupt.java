// Thread1 class extends Thread
class Thread1 extends Thread {
    Thread1(String s) {
        super(s); // Call parent constructor with thread name
    }

    public void run() {
        System.out.println(getName());
        try {
            Thread.sleep(60000 * 10); // Sleep for 10 minutes (will be interrupted)
        } catch (Exception e) {
            System.out.println("Interrupted forcefully: " + e);
        }
        System.out.println(getName() + " dead");
    }
}

// Thread2 class extends Thread, used to interrupt Thread1
class Thread2 extends Thread {
    Thread1 t;

    Thread2(String s, Thread1 t) {
        super(s);   // Set thread name
        this.t = t; // Reference to Thread1
    }

    public void run() {
        System.out.println(getName());
        t.interrupt(); // Interrupt Thread1

        try {
            Thread.sleep(1000); // Sleep to simulate processing
        } catch (Exception e) {
            // Ignored
        }

        System.out.println(getName() + " dead");
    }
}

// Main class to run the threads
class Interrupt {
    public static void main(String s[]) {
        Thread1 t1 = new Thread1("thread1");
        t1.setPriority(10); // Set high priority

        Thread2 t2 = new Thread2("thread2", t1); // Pass t1 to t2

        t1.start(); // Start Thread1
        t2.start(); // Start Thread2 (which interrupts t1)
    }
}
