
public class fibonacci {
    public static void main(String[] args) {
         int  a = 0 , b = 1 , n = 10 ; 

          if(a==0){
            System.out.print(a + " " + 1);
          }

          for(int i = 0 ; i<n ; i++)
          {
             int c = a+b;
             
              if(c >= a && c<=n){
                 System.out.print(" " + c );
              }

              b =c ;
              a = b;
          }
    }
}
