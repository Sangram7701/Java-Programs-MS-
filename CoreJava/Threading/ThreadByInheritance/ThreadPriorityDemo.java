/**
 * Main class to demonstrate thread priorities
 */
public class ThreadPriorityDemo {
    public static void main(String[] args) {
        // Set main thread priority to maximum
        Thread.currentThread().setPriority(Thread.MAX_PRIORITY);
        System.out.println("Main thread priority: " + Thread.currentThread().getPriority());

        // Create threads
        Thread1 t1 = new Thread1("Thread1");
        Thread2 t2 = new Thread2("Thread2");
        Thread3 t3 = new Thread3("Thread3");

        // Set thread priorities
        t1.setPriority(Thread.MIN_PRIORITY);    // Priority 1
        t2.setPriority(Thread.NORM_PRIORITY);   // Priority 5
        t3.setPriority(Thread.MAX_PRIORITY);    // Priority 10

        // Start all threads
        t1.start();
        t2.start();
        t3.start();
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