/* 
yield() method ka use currently running thread ko pause karne ke liye kiya jaata hai 
taaki doosre threads ko execution ka mauka mil sake.

- Ek thread ko virtual CPU se hataakar Ready state mein bhej diya jaata hai.
- yield() method Thread class ka static method hai.
*/

class MyThread extends Thread {
    public MyThread() {
        // Constructor
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Counting: " + i);
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                // Exception handle
            }
        }
    }
}

public class YieldEx {
    public static void main(String[] args) {
        MyThread ct = new MyThread();
        ct.start();

        try {
            Thread.sleep(1000);
        } catch (Exception e) {
            // Exception handle
        }

        Thread.yield(); // yield call
        System.out.println("main ");
    }
}
