package Abstraction;

public class StudentServiceDetails extends StudentsService {


    @Override
    public String getStudents() {
        System.out.println("getting details from db");
        return "getAll students";
    }

    @Override
    public void saveStudents() {

        System.out.println("saving details from db");

    }
}
