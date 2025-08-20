class Shared {
    static int x, y;

    synchronized static void show(String s, int a) {
        x = a;
        System.out.println("starting in static synchronized method " + s + " " + x);
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }
        System.out.println("exit from static synchronized method " + s + " " + x);
    }

    synchronized int add(int a, int b) {
        System.out.println("inside add method " + Thread.currentThread().getName());
        x = a;
        y = b;
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }
        return x + y;
    }

    synchronized void show1(String s, int a) {
        System.out.println("starting show1 " + s);
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }
        System.out.println("ending show1 " + s);
    }

    void show2(String s, int a) {
        System.out.println("starting in method " + s);
        synchronized (this) {
            x = a;
            System.out.println("starting in block " + s + " " + x);
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
            }
            System.out.println("exit from block " + s + " " + x);
        }
    }

    Temp t = new Temp();

    void show3(String s, int a) {
        System.out.println("starting in method " + s);
        synchronized (t) {
            t.dilTohPagalHai(s);
        }
    }

    synchronized void show4(String s, int a) {
        x = a;
        System.out.println("starting in method " + s + " " + x);
        try {
            wait(2000); // wait for 2 seconds OR until notified (won't throw error like suspend)
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("exit from method " + s + " " + x);
    }

    public static void main(String[] args) {
        Shared obj = new Shared();

        Thread t1 = new Thread(() -> obj.show1("T1", 10));
        Thread t2 = new Thread(() -> obj.show2("T2", 20));
        Thread t3 = new Thread(() -> obj.show3("T3", 30));
        Thread t4 = new Thread(() -> obj.show4("T4", 40));
        Thread t5 = new Thread(() -> Shared.show("T5", 50));

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }
}

class Temp {
    void dilTohPagalHai(String s) {
        System.out.println("starting haa mai hooooooooooooooo in dilTohPagalHai " + s);
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }
        System.out.println("ending from dilTohPagalHai " + s);
    }
}
