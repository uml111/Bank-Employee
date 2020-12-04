package Multithreading;

public class ThreadJoinMethod extends Thread{

    public void run(){

        for(int i=1;i<=5;i++){

            try {
                Thread.sleep(500);
            }
            catch(InterruptedException e) {
                System.out.println(e);
            }
                System.out.println(i);

            }
        }

    public static void main(String[] args) {

        ThreadJoinMethod tjm1=new ThreadJoinMethod();
        ThreadJoinMethod tjm2=new ThreadJoinMethod();
        ThreadJoinMethod tjm3=new ThreadJoinMethod();

        tjm1.start();

        try{
            tjm1.join();
    }
      catch (InterruptedException e) {
          System.out.println(e);
      }
            tjm2.start();
            tjm3.start();
      }
    }


