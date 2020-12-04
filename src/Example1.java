public class Example1 {

    public static void main(String[] args) {

        System.out.println("Welcome");
        int age;
        age=51;
        String gender ="male";
      //if else
     //   if(age>18) {

     //   System.out.println("can vote as age is:  "+age);
     //   }
     //   else {
     //       System.out.println("can't vote as age is: " +age);
     //   }


     //if-else if using && operator
    //if(age>18) {

       // System.out.println("can vote as age is:  " + age);
   // }else if( age >18 && age <50) {

       // System.out.println("can vote  as age is: " + age+ "and voter is young as well");

    //}else if( age >50) {
      //  System.out.println("can vote as age is: " + "voter is old");
   // }
    //else{

      //  System.out.println("can't vote as age is "+ age);

   // }

        //if- else if using || operator

        if(age>18) {

            System.out.println("can vote as age is:  " + age);
        }else if( age >18 && age <50) {

            System.out.println("can vote  as age is: " + age + "and voter is young as well");
        }
        else if( age >50 || gender.equals("male")) {

            System.out.println("can vote  as age is: " + age + "and voter is old and male");
        }
        else if( age >50 || gender.equals("female")) {

            System.out.println("can vote  as age is: "+ age + "and voter is old and female");
        }

        else

    {

        System.out.println("can't vote as age is " + age);

    }
            int age1=10;
        }
    }

