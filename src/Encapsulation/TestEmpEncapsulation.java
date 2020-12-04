package Encapsulation;

public class TestEmpEncapsulation {

    public static void main(String[] args) {

     EncapsulationExmpl ee=new EncapsulationExmpl();

     ee.setEmpname("Aryan");
     ee.setAge(22);
     ee.setEmpid("EA321");

     System.out.println("Employee name :" +ee.getEmpname());
     System.out.println("Employee age :" +ee.getAge());
     System.out.println("Employee id :"+ee.getEmpid());


    }





}
