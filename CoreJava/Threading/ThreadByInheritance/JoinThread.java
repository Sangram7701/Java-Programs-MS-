/**
 * This program demonstrates thread joining in Java
 */
public class JoinThread {
    public static void main(String[] args) {
        // Create threads
        Thread1 t1 = new Thread1("Thread-1");
        Thread2 t2 = new Thread2("Thread-2");
        Thread3 t3 = new Thread3("Thread-3");
        
        // Start all threads
        t1.start();
        t2.start();
        t3.start();
        
        try {
            // Wait for all threads to complete
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            System.err.println("Main thread interrupted while waiting");
        }
        
        // Main thread continues after all threads complete
        System.out.println("\nAll threads have completed execution");
        System.out.println("Main thread continuing work...");
        
        // Main thread does some work
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " - Main thread iteration " + i);
        }
    }
}

/**
 * Thread class that runs for 5 iterations
 */
class Thread1 extends Thread {
    public Thread1(String name) {
        super(name);
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " running iteration " + i);
            try {
                Thread.sleep(1000); // 1 second delay
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupted");
            }
        }
        System.out.println(getName() + " completed");
    }
}

/**
 * Thread class that runs for 10 iterations
 */
class Thread2 extends Thread {
    public Thread2(String name) {
        super(name);
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(getName() + " running iteration " + i);
            try {
                Thread.sleep(1000); // 1 second delay
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupted");
            }
        }
        System.out.println(getName() + " completed");
    }
}

/**
 * Thread class that runs for 15 iterations
 */
class Thread3 extends Thread {
    public Thread3(String name) {
        super(name);
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 15; i++) {
            System.out.println(getName() + " running iteration " + i);
            try {
                Thread.sleep(1000); // 1 second delay
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupted");
            }
        }
        System.out.println(getName() + " completed");
    }
}