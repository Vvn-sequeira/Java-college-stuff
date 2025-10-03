import java.util.* ;


abstract class Shape {
     
    int a , b ;
    abstract void  printArea(); 

}

class Triangle extends Shape{
     
    Triangle(int a , int b )
    {
          this.a = a ;
           this.b = b ;
    }

    public void printArea(){
         System.err.println("Trainagle area is : " + a*b/2);
    }
}
class Rectangle extends Shape{
     
    Rectangle(int a , int b){
         this.a = a ;
         this.b = b; 

    }

    public void printArea(){
         System.err.println("the area of Reactangle is : " + a*b);
    }
}
class Ellips extends Shape{
     
    Ellips(int a , int b )
    {
         this.a = a ;
         this.b = b ;
    }

    public void printArea(){
         System.err.println("the area of Ellips is : " + 3.14*a*b);
    }
}

public class Area {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Triangle t = new Triangle(6, 6);
        Rectangle r = new Rectangle(23, 12);
        Ellips e = new Ellips(12, 12);

        t.printArea();
        r.printArea();
        e.printArea();

        sc.close();
    }
    
}
