import java.util.*;
class A2 {
    
     static void function1(int a){
        try{
        int c = a / 0;
        System.out.println("done execution");
        }
        catch(Exception s){
            System.out.println(s);
        }
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
      int[] arr = new int[5];
      System.out.println("Enter the Index of the Array to be accessed");
        try {
            int index = sc.nextInt();
            System.out.println("Value : " + arr[index]);
            function1(10);          
        }
        catch(ArithmeticException ae){
            System.out.println(ae);
        }
        catch(InputMismatchException x){

            System.out.println(x + " Entered an incorrect Input man");
        }
        catch(ArrayIndexOutOfBoundsException x){

            System.out.println(x );
        }
        finally{
            System.out.println("Execution continue");
        }
    }
}

