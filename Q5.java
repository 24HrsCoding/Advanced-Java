package AdvanceJava;


class HelloThread extends Thread {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Hello");
            try {
                Thread.sleep(500); // pause for half a second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class WorldThread extends Thread {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("World");
            try {
                Thread.sleep(500); // pause for half a second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Q5 {
    public static void main(String[] args) {
        HelloThread t1 = new HelloThread();
        WorldThread t2 = new WorldThread();

        // Start both threads
        t1.start();
        t2.start();
}
}
