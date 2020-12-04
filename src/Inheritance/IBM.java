package Inheritance;

public class IBM extends Company{

    public void IBMdetails(){

       System.out.println("IBM is a process organised ");
    }

    public static void main(String[] args) {

        IBM A= new IBM();
        A.IBMdetails();
        A.regularcompany();
    }

}

