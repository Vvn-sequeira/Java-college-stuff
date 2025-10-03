import java.util.Scanner;

public class quiz {
 
   static int score =0;

    public static boolean check(int answer , int ans)
    {
         if(ans == answer)
         {
             System.out.println("correct");
             score += 5;
             return true;
         }
         else{
              System.out.println("Incorect");
         }
         return false;
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("well come to the quizzz  \n rules: 1. ans both quetion correctly and get 5 marks for each q  \n 2. type the ans not the option \n  OK.. let's begin");
       
        System.out.println("what is 1+1 = ?");
        System.out.println(" 1. 1 \n 2. 2 \n 3. 4 \n 4. 6 ");
        int answer = sc.nextInt();
        check(answer , 1+1);

        System.out.println("what is 1+10 = ?");
        System.out.println(" 1. 1 \n 2. 2 \n 3. 4 \n 4. 11 ");
         answer = sc.nextInt();
        check(answer , 1+10);


        if(score < 5)
        {
             System.out.println("Result --> falid");

        }
        else{
              System.out.println("Result --> Pass");
              System.out.println("Marks --> "+score);
        }


        sc.close();
    }
}