package Multithreading;

public class MultithreadingRunnable  implements Runnable{

    public void run() {

        try {
            System.out.println("Thread is running");
            Thread.sleep(500);
        } catch (InterruptedException e) {

            System.out.println(e);
        }
    }
    public static void main(String[] args) {

        MultithreadingRunnable mr1=new MultithreadingRunnable();
        //MultithreadingRunnable mr2=new MultithreadingRunnable();
        Thread m1=new Thread(mr1);
        //Thread m2=new Thread(mr2);

        m1.start();
       // m2.start();;

    }


    }

