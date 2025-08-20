import java.awt.*;
import javax.swing.*;

public class ShutdownHooks implements Runnable {
    public void run() {
        System.out.println("*** Application Shutting down ****");

        ShutdownHooks1 hook = new ShutdownHooks1();
        Thread t1 = new Thread(hook);
        t1.start();

        try {
            t1.join();
        } catch (Exception e) { }

        System.out.println("*** After Backup ****");
    }
}

class ShutdownHooks1 implements Runnable {
    public void run() {
        System.out.println("*** Taking backup and closing resources ****");

        try {
            Thread.sleep(1000 * 5); // Sleep for 5 seconds
        } catch (Exception e) { }
    }
}

class RunHookup {
    public static void main(String[] args) {
        Runtime runTime = Runtime.getRuntime();
        ShutdownHooks hook = new ShutdownHooks();

        // Registering the Shutdown Hook
        runTime.addShutdownHook(new Thread(hook));

        // Optional crash simulation (comment it if you want GUI to show up)
        // int x = 10 / 0;

        // GUI frame
        JFrame testFrame = new JFrame("Test Frame");
        testFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        testFrame.setSize(400, 400);
        testFrame.setVisible(true);

        System.out.println("hello");
        
        // Force shutdown to test shutdown hook
        // System.exit(0); // Uncomment to test the shutdown hook manually
    }
}
