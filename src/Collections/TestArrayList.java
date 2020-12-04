package Collections;

import java.util.*;

public class TestArrayList {

    public static void main(String[] args) {

        int i;

        ArrayList<String>name=new ArrayList<String>();
        name.add("Tony");
        name.add("Sonu");
        name.add("Raju");
        name.add("Sony");
        name.add("Lisa");


        System.out.println("Size of the name list:  "+name.size());
        System.out.println("Is Raju present in the list: "+name.contains("Raju"));


        for(i=0;i<name.size();i++){
            System.out.println("name:  "+name.get(i) +" on index "+i);
        }
      Collections.sort(name);

        System.out.println("After sorting");

        for(i=0;i<name.size();i++){
            System.out.println("name:  "+name.get(i) +" on index "+i);
        }
        name.remove("Raju");

        System.out.println("After removing Raju ");
        System.out.println("size of the name list:  "+name.size());


        for(i=0;i<name.size();i++){
            System.out.println("name:  "+name.get(i) +" on index "+i);
        }

       // System.out.println("Index at 2: "+name.get(2));


     /*   //Traversing list through Iterator
        Iterator itr=name.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());*/
        }
}
