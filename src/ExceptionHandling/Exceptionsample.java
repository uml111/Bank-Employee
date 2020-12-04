package ExceptionHandling;

public class Exceptionsample {

    public static void main(String[] args) {

        System.out.println("This is the test in beginning");

       // String str=null;
       // System.out.println(str.length());

        try {

            int data=50/0;

        }
        catch (ArithmeticException e) {

            System.out.println("Arithmatic Exception Occured");

        }
         catch (NullPointerException e){

            System.out.println("Null Pointer Exception Occured");

         }

        try{
            int num=Integer.parseInt("test");
            System.out.println(num);

        }
        catch(NumberFormatException e){
            System.out.println("Number Format Exception Occured");
        }
        try{

            int a[]=new int[5];
            a[10]=50;
        }

        catch(ArrayIndexOutOfBoundsException e){

            System.out.println("ArrayIndexOutOfBoundsException Occured");
        }
        catch(Exception e){

            System.out.println("Exception Occured");
            e.printStackTrace();
        }

        finally {
            System.out.println("This will get exceuted in both the condition");
        }
            System.out.println("This is the test in end");
            System.out.println("This is the test in end");
            System.out.println("This is the test in end");

        }


    }

