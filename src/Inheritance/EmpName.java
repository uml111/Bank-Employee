package Inheritance;



public class EmpName {

    private String firstname;
    private String lastname;
    private String middlename;

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getMiddlename() {
        return middlename;
    }

    public void setMiddlename(String middlename) {
        this.middlename = middlename;
    }

    public static void main(String[] args) {

        Infosys I = new Infosys();
        I.setAge(35);
        I.setDepartment("ABC");
        I.setSalary(1000000);

        EmpName EN = new EmpName();
        EN.setFirstname("Aryan");
        EN.setMiddlename("Sagar");
        EN.setLastname("Uppara");


        I.setEmpname(EN);

        System.out.println("Employee age is:  " + I.getAge());
        System.out.println("Employee name is  "+I.getEmpname().getFirstname());
         System.out.println("Employee name is: "+I.getEmpname().getMiddlename());
         System.out.println("Employee name is: "+I.getEmpname().getLastname());

    }

    }



