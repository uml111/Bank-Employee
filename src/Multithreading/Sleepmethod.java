package Multithreading;

public class Sleepmethod extends Thread{

    public void run() {
        for (int i = 1; i < 5; i++) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
            System.out.println(i);
        }
    }

    public static void main(String args[]) {
        Sleepmethod s1 = new Sleepmethod();
        Sleepmethod s2 = new Sleepmethod();

        s1.start();
        s2.start();
    }
}
