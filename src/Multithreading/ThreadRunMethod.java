package Multithreading;

public class ThreadRunMethod extends Thread {

    public void run() {

        for (int i=1;i<=5;i++) {

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {

                System.out.println(e);
            }
                System.out.println(i);
            }
        }

    public static void main(String[] args) {

        ThreadRunMethod trm1=new ThreadRunMethod();
        ThreadRunMethod trm2=new ThreadRunMethod();

        trm1.run();
        trm2.run();
    }

}


