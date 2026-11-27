import java.util.*;
class A1 { 
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        try {

             int a = sc.nextInt();
             int b = 2;
             int c = b/a;
        }
        catch(Exception ae){
            System.out.println(ae);
        }
        catch(InputMismatchException x){

            System.out.println(x + " Entered an incorrect Input man");
        }
        catch(ArithmeticException e){
            System.out.println(e);

        }
       


        

    }
}