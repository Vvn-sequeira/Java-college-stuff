import java.util.*;


interface banks 
{
     int minBal = 1000;
     void Checkbal();
}

class Customer 
{
     int custID ;
     String custName , accType ;

     void custSet(int id , String name , String type )
     {
         custID = id ;
         custName = name ;
         accType = type;
     }

     void custDisplay()
     {
         System.out.println("custID : " + custID + "\n cust Name : " + custName + " \n  acc type : " + accType);
     }

}

class Transaction extends Customer implements banks 
{
     double bal ;

     void setAccbal(double b )
     {
         if( b >= minBal){
             bal = b; 
         }else{
             System.out.println("Denied !! minbal should be more that "+ minBal);
            return ;
         }
     }
   public void Checkbal(){
         System.out.println("your acc bal is : "+ bal);
    }
     void DepositMoney(double Money){
           
            bal = bal + Money;
            System.out.println("the balance hass been updated ");
            Checkbal();
     }

     void Withdraw(double money){
         if( (bal - money) < minBal){
             System.out.println("the bal should be "+ minBal);
             return;
         }else{
             bal = bal - money ;
             Checkbal();
         }
     }
}

public class Bankbalence {
 
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        Customer c = new Customer();
        Transaction t = new Transaction(); 

         c.custSet(0, "vivian", "savings");        
         c.custDisplay();

         t.setAccbal(1000);
         t.Checkbal();
         t.DepositMoney(3000);
         t.Withdraw(100);

         sc.close();
    }
    
}