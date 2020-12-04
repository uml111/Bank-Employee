package Equalsmethod;

public class ComparingObjects {

    public static void main(String[] args) {

        Person P = new Person("Apple", 20);
        Person P1 = new Person("Apple", 20);

        if (P.equals(P1)) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }

    /*   if (P == P1)
            System.out.println("True");
    }
    else{
        System.out.println("False");

        }*/
    }
}



