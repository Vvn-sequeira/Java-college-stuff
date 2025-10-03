
public class productofOpp {
    public static void main(String[] args) {
        int a = 134 , b = 345 ,  sum = 0 ;

         while (a!=0 && b!=0) {
            
              int d = a%10;
              int e = b%10 ;
              sum += (d*e) ;

              a /= 10;
              b /= 10 ;
         }

          System.out.println("The sum of corresponding is : " + sum );
    }
}
