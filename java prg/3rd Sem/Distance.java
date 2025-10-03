import java.util.* ; 
class dist{
 
     double inch , Feet ;

    dist(){
         inch = 0 ;
         Feet = 0 ;
    }

    dist( double inch , double Feet )
    {
          this.inch = inch ;
          this.Feet = Feet ; 

    }

    void sum( dist d1  , dist d2)
    {
          inch = d1.inch + d2.inch ;
          Feet = d1.Feet + d2.Feet + (inch / 12) ;
          inch = inch % 12 ;
    }

    void display()
    {
         System.err.println("the Feet : " + Feet );
         System.err.println("the inch : " + inch);
    }
}
public class Distance {

public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    
    dist d1 = new dist(11.3 , 10.3);
    dist d2 = new dist(23 , 90);
    dist d = new dist();

    d.sum(d1, d2);
    d.display();
    sc.close();
}
    
}


