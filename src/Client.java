public class Client {

    public static void main(String args[]){

     String ClientName;
     String ClientId;
     int Clientbalance;
     int ClientMobileNum;

     Bank b=new Bank();

     b.setClientName("Aryan");
     b.setClientId("6376436");
     b.setClientbalance(56888889);
     b.setClientmobilenumber(655677790);

     System.out.println("client Name is:"+b.getClientName());
     System.out.println("Client Id"+b.getClientId());
     System.out.println("ClientBalanece:"+b.getClientbalance());
     System.out.println("ClientMobilenumber:"+b.getClientbalance());



    }
}
