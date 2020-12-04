package Multithreading;

public class Multithreadsample extends Thread {

    public void run() {

        try {
            System.out.println("Thread is running");
            Thread.sleep(500);
        } catch (InterruptedException e) {

            System.out.println(e);
        }
    }
    public static void main(String args[]){

                Multithreadsample m1 = new Multithreadsample();
                Multithreadsample m2= new Multithreadsample();

                m1.start();
                m2.start();
            }
        }



