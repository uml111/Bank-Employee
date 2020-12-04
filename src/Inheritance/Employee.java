package Inheritance;

public class Employee extends Bank {  //Is A relation ship

    public void EmployeeDetails() {

        System.out.println("Bank of America Employee");
    }

    public static void main(String[] args) {


        Employee E=new Employee();
        E.EmployeeDetails();
        E.BankOfAmerica();

        Employee E1= new Employee();
        E1.BankOfAmerica();
        E1.EmployeeDetails();
                


    }


}
