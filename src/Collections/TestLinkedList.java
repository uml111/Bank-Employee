package Collections;

import java.util.*;

public class TestLinkedList {

    public static void main(String[] args) {

        int i;

        LinkedList<Integer> rollnos = new LinkedList<Integer>();
        rollnos.add(23);
        rollnos.add(25);
        rollnos.add(45);
        rollnos.add(43);

        Collections.sort(rollnos);

        for (i = 1; i <= 4; i++) {

            rollnos.add(i);

            System.out.println(rollnos);

            rollnos.remove(2);

            System.out.println(rollnos);
        }
            for (i = 0; i < rollnos.size(); i++) {

                System.out.print(rollnos.get(i) + "   ");
            }

          /*  //Traversing list through iterator
            Iterator<Integer> itr = rollnos.iterator();
            while (itr.hasNext()) {
                System.out.println(itr.next());
            }*/

        }
    }


