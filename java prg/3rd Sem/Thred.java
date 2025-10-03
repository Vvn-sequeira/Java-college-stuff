import java.util.*;
import java.lang.Thread;

class Cube extends Thread{
     int x ;
     Cube( int x )
     {
          this.x = x ;

     }

     public void run(){
         System.err.println("the cube is : "+ x*x*x);
     }
}

class Squre extends Thread{
     int x ;
     Squre(int x)
     {
          this.x = x ;

     }

     public void run(){
          System.err.println("the squre is : " + x*x);
     }
}

public class Thred extends Thread {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);


        Random r = new Random();

        for(int i=0 ; i<10 ; i++)
        {
              int r1 = r.nextInt(10);
              System.err.println("the integer is : "+ r1);

              if(r1 % 2 == 0){
                  
                  Squre s = new Squre(r1);
                  s.start();
              }else{
                 Cube c = new Cube(r1);
                 c.start();
              }

              try {
                  sleep(1000);    
              } catch (Exception e) {
                   System.err.println(e);
              }
        }

        sc.close();
    }
    
}
