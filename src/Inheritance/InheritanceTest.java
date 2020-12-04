package Inheritance;

public class InheritanceTest {
    public static void main(String[] args) {

        Student student = new Student();
        student.setRollno(12);
        student.setName("John");
        student.setDepartment("c");

        Address address=new Address();
        address.setStreet1("2020 horse shoe lane");
        address.setStreet2("3030 charles road");
        address.setCity("California");


        student.setAddress(address);

        System.out.println("Name of the student:  "+student.getName());
        System.out.println("city of the student:   " + student.getAddress().getCity());
    }

}
