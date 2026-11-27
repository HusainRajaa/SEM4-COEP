import java.util.*;

class Assignment15 {
     int a,b;
    

     void initialise(){
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextInt();


     }

     void apply(){
         double c = a/b;
      System.out.println("Add = "  +  (a + b));
      System.out.println("Divide = " + (double)(a/b));
      System.out.println("Multiple = " + (a*b));
      System.out.println("Subtraction = " + (a-b));
     }


     public static void main(String args[]){
        Assignment15 aa = new Assignment15();
        aa.initialise();
        aa.apply();
     }
}