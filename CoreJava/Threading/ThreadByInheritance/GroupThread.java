class Thread1 implements Runnable {
    public void run() {
        for (int i = 1; i <= 15; i++) {
            System.out.println(Thread.currentThread().getName());
            try {
                Thread.sleep(1000); // Sleep for 1 second
            } catch (Exception e) {
                // Handle exception if needed
            }
        }
    }
}

public class GroupThread {
    public static void main(String[] args) {
        ThreadGroup tg = new ThreadGroup("rr"); // Create a thread group

        Thread1 t1 = new Thread1(); // Runnable object

        // Create threads in the thread group
        Thread t3 = new Thread(tg, t1, "thread1");
        Thread t4 = new Thread(tg, t1, "thread2");
        Thread t5 = new Thread(tg, t1, "thread3");

        // Start the threads
        t3.start();
        t4.start();
        t5.start();

        try {
            Thread.sleep(5000); // Main thread sleeps for 5 seconds
        } catch (Exception e) {
            // Handle exception if needed
        }

        System.out.println("Main thread: " + Thread.currentThread().getName());

        tg.stop(); // ❌ Deprecated - forcefully stops all threads in the group
    }
}
