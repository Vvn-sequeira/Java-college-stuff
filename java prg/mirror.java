public class mirror {
    public static void main(String[] args) {
          
         int[] arr = {1,0,3,2} ;

         for(int i=0 ; i<arr.length ; i++){
             System.out.println("Arr["+i+"]  = " + arr[i]);
         }

         for( int i=0 ; i<arr.length ; i++)
         {
              if(arr[arr[i]] != i)
              {
                  System.out.println("the array is not Mirror inverse");
                  System.exit(0);
              }
         }
          System.out.println("the array is a Mirror inverse");
         
     }
}
