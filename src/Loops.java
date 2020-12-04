import com.sun.source.tree.WhileLoopTree;

public class Loops {

    public static void main(String[] args) {

        //for loop incremental
        int i;

        for (i = 1; i <= 10; i++) {
            System.out.println("value of i with incremental: " + i);
        }
        //i++
        //i=i+1;


        //for loop decremental

        for( i =10;  i>=0; i--){

            System.out.println("value of i with decremental:" + i);
        }
        //i++
        //i=i-1;


        //while
        int j=0;
        while(j<10){
            System.out.println("value of j " + j);
            j++;
        }


        //do while
        int k=0;
        do {
            System.out.println("value of k is: " + k);
            k++;
        }while(k<=10);
        }
    }

