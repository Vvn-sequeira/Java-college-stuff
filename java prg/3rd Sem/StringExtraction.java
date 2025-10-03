import java.util.* ; 

public class StringExtraction {
  public static void main(String[] args) {
     
    Scanner sc = new Scanner(System.in);

    System.err.println("enter the string to extract");
    String s = sc.nextLine();

    System.err.println("enter the M and N value for extraction ");
    int M = sc.nextInt();
    int N = sc.nextInt();

    if(M<0 || M>N || N<M || N>s.length() ){
         System.exit(0);

    }else{
         System.err.println("the substring is : " + s.substring(M, N));
    }

    sc.close();
  }   
}
