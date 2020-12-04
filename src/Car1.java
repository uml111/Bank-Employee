public class Car1 {

    public static void main(String args[]) {

        String Name;
        String Color;
        String Model;

        Car c = new Car();
        c.setColor("Black");
        c.setName("BMW");
        c.setModel("X3");
        System.out.println("The color is:"+c.getColor());
        System.out.println("Name is : "+c.getName());
        System.out.println("Model is:"+c.getModel());
    }
}
