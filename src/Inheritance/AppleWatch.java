package Inheritance;

public class AppleWatch extends Watch {

    public void AppleWatchDetails() {

        System.out.println("This is an Apple watch");

    }

    public static void main(String[] args) {
       AppleWatch  AW= new AppleWatch();
       AW.AppleWatchDetails();
       AW.DigitalWatch();
       System.out.println("Color   " +AW.Color);
       System.out.println("size  "+AW.size);
    }
}

