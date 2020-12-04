package Collections;

import java.util.*;

public class LinkedListExmpl {

    public static void main(String[] args) {

        int i;

        LinkedList<String>carnames=new LinkedList<String>();
        carnames.add("mercedes");
        carnames.add("Audi");
        carnames.add("Nexa");
        carnames.add("Honda");


        for( i=0;i<carnames.size(); i++){

            System.out.println("carnames: "+carnames.get(i)+"on index"+i);

        }

        System.out.println("carnames size is: "+carnames.size());
        carnames.remove("Nexa");
        System.out.println("carnames size is:  "+carnames.size());



    }
}


