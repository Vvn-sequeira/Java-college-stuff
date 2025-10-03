import java.util.*;
public class sumofProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        System.out.println("Enter two No . ");
        int no1 = sc.nextInt();
        int no2 = sc.nextInt();

       while (no1 != 0 && no2 != 0) {
             
              int a = no1 % 10 ;
              int b = no2 % 10 ;
              
              sum += (a*b);

              no1 = no1/10 ;
              no2= no2/10;
       }

       System.out.println("the sum of Product of the correspounding No is : " + sum);
       sc.close();
    }
}
