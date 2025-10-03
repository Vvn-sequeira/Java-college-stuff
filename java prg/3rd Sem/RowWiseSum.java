import java.util.*;
public class RowWiseSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Row's of the array ");
        int row = sc.nextInt();
        int[][] row1 = new int[row][];

        for( int i=0 ; i<row ; i++){
             System.out.println("enter the no of ele to the arr"+(i+1));
             int ele = sc.nextInt();
             row1[i] = new int[ele];

            System.out.println("Enter values to the arr"+ (i+1));
             for( int j =0  ; j<ele ; j++){
                 row1[i][j] = sc.nextInt();
             }
        }
        // Row wise sum 

        for( int i=0 ; i<row ; i++){
             
            int sum = 0;
            for(int j=0 ; j<row1[i].length ; j++)
            {
                 sum += row1[i][j] ;
            }

            System.out.println("The sum of Row wise : " + (sum ));
        }

        sc.close();
    }
}
