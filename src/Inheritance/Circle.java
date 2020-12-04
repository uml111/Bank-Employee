package Inheritance;

public class Circle {

    Operation op;
     double pi=3.14;

     double area(int radius){

         op=new Operation();
         int rsquare =op.square(radius);//code reusability
         return pi= rsquare;
     }

    public static void main(String[] args) {
        Circle c=new Circle();

        double areaofCircle=c.area(3);
        System.out.println("Area of the Circle:  "+ areaofCircle);

    }
}
