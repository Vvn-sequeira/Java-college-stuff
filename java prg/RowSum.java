import java.util.Scanner;

public class RowSum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in ); 
      
        System.out.println("Enter teh No' of Row's To the The Matrix");
        int Nrow = sc.nextInt();

        int Mat[][] = new int[Nrow][];

        for(int i=0 ; i<Nrow  ; i++)
        {
              System.out.println("enter the No of COLUMN to the "+i+1+" Row");
              int Ncol = sc.nextInt();

              Mat[i] = new int[Ncol];

              System.out.println("Enter the ELEMENT for the col to the  Row "+i);
              for(int j=0 ; j<Ncol ; j++)
              {
                 Mat[i][j] = sc.nextInt();
              }
        }


        for(int i=0 ; i<Mat.length  ; i++)
        {
           int  Sum = 0;
             for(int j=0 ; j<Mat[i].length ; j++)
             {
                Sum += Mat[i][j];
             }

             System.out.println("The Sum of the "+i+" Row is : "+ Sum);
        }

        sc.close();
    }
    
}
