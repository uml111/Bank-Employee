package Inheritance;

public class StudentConstructor  {

    private int rollno;

    private String name;

    private AddressCons addressCons;

    private String department;

    public StudentConstructor(){
    }

    public StudentConstructor(int rollno, String name, AddressCons address, String department) {
        this.rollno = rollno;
        this.name = name;
        this.addressCons = address;
        this.department = department;
    }

    public StudentConstructor(int rollno, String name) {
        this.rollno = rollno;
        this.name = name;
    }

    public int getRollno() {
        return rollno;
    }



    public String getName() {
        return name;
    }


    public AddressCons getAddressCons() {
        return addressCons;
    }

    public String getDepartment() {
        return department;
    }


    public static void main(String[] args) {

        AddressCons ac=new AddressCons();

        AddressCons ac1=new AddressCons("s1","s2","NY");

        StudentConstructor SC=new StudentConstructor();

        StudentConstructor SC1=new StudentConstructor(111,"ABC",ac1,"D");

        System.out.println("Name of the student: " + SC1.getName());
        System.out.println("Address: "+ SC1.getAddressCons());



        StudentConstructor SC2= new StudentConstructor(234,"DEF");

        System.out.println("roll no of the student:  "+SC2.getRollno());
        System.out.println("Name of the student"+ SC2.getName());


    }


}
