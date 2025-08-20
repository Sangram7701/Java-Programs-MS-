class Shared {
    private boolean dataAvailable = false;

    synchronized void produce() {
        try {
            Thread.sleep(1000); // simulate time to produce data
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        dataAvailable = true;
        System.out.println("Producer: Data produced.");

        notify(); // notify waiting consumer
    }

    synchronized void consume() {
        while (!dataAvailable) {
            try {
                System.out.println("Consumer: Waiting for data...");
                wait(); // wait until data is available
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Consumer: Consumed data.");
    }
}

// Producer thread
class Producer extends Thread {
    Shared shared;

    Producer(Shared shared) {
        this.shared = shared;
    }

    public void run() {
        shared.produce();
    }
}

// Consumer thread
class Consumer extends Thread {
    Shared shared;

    Consumer(Shared shared) {
        this.shared = shared;
    }

    public void run() {
        shared.consume();
    }
}

// Main class
public class WaitNotifyExample {
    public static void main(String[] args) {
        Shared shared = new Shared();

        Consumer consumer = new Consumer(shared);
        Producer producer = new Producer(shared);

        consumer.start(); // start consumer first (will go into wait)
        producer.start(); // then start producer (will notify)
    }
}
