package Abstraction;

public class TestingClass {

    public static void main(String[] args) {

        StudentServiceDetails studentServiceDetails=new StudentServiceDetails();
        studentServiceDetails.display();
        studentServiceDetails.getStudents();
        studentServiceDetails.saveStudents();

        StudentsService studentsService=new StudentsService() {
            @Override
            public String getStudents() {
                return null;
            }

            @Override
            public void saveStudents() {

            }
        };

        studentsService.display();

    }
}
