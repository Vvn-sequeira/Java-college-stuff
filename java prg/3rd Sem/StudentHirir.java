import java.util.*;

class Student{
     int Id ; 
     String name ; 

}

class St_exam extends Student{
     int m1 , m2 , m3 ;
     int total ; 

}

class St_result extends St_exam {
     
    double percentage ;
    String grade ;
      
    Scanner sc = new Scanner(System.in);
    void Accept(){
         System.err.println("enter st name \n st Id  \n st marks in 3 sub ");
         Id = sc.nextInt();
         name = sc.nextLine();
         m1 = sc.nextInt();
         m2 = sc.nextInt();
         m3 = sc.nextInt();
    }

    void calculate(){

        total = m1 + m2 + m3 ;
        percentage = total * 100 / 300 ;

        if(m1 < 35 || m2 < 35 || m3 < 35 )
        {
             grade = "Fail";
        }

        if(percentage > 85)
        {
              grade = "Distinction";
        }
        else if (percentage > 70) {
            grade = "First class";
        }
        else if(percentage > 60)
        {
              grade = "Second class";
        }
        else if(percentage > 35){
              grade = "Pass";
        }
        else{
              grade = "Fail";
        }
         
    }
}

public class StudentHirir {
    
}
