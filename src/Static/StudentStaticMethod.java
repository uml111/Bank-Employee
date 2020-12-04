package Static;

import Inheritance.Address;

public class StudentStaticMethod {

    int rollno;
    String name;
    Address address;
    public static String SCHOOL_NAME="CTA";

    static{
        System.out.println("This will be called even before any object is created at the time of class loading.");
    }

    static void StudentWelcomeMessage(){

        System.out.println("Welcome to the school");

    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

}
