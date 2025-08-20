import java.util.*;
import javax.swing.JFrame;

// Task class that will be scheduled by the Timer
class Task extends TimerTask {
    int count = 1;  // Counter to track how many times the task runs

    // This method defines the task to be run at scheduled time
    public void run() {
        // Optional: Stop after 10 executions
        // if(count == 10)
        //     System.exit(0);

        // Create and show a new JFrame window
        JFrame f = new JFrame();
        f.setSize(400, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);

        System.out.println("Frame " + count + " created");
        count++;
    }
}

// Main class to schedule the task
public class TaskScheduling {
    public static void main(String[] args) {
        // Create a Timer instance
        Timer timer = new Timer();

        int delay = 5000;  // Initial delay: 5 seconds
        int period = 1000; // Repeat every 1 second

        // Schedule the Task to run repeatedly at fixed rate
        timer.scheduleAtFixedRate(new Task(), delay, period);
    }
}
