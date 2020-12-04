package Collections;

import java.util.*;

public class HashsetExmpl {

    public static void main(String[] args) {

        //  String countries;

        HashSet<String> countries= new HashSet<String>();
        countries.add("India");
        countries.add("America");
        countries.add("Australia");
        countries.add("South Africa");

        Iterator<String> itr = countries.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
        System.out.println("List contains India or not:"+countries.contains("India"));
        countries.remove("Australia");
        System.out.println("List after removing Australia:"+countries);

        }
    }

