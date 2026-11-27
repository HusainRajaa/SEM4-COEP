import java.util.*;
class A2 { 
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
      int[] arr = new int[5];
      System.out.println("Enter the Index of the Array to be accessed");
        try {
            int index = sc.nextInt();
            System.out.println("Value : " + arr[index]);

          
        }
        catch(ArithmeticException ae){
            System.out.println(ae);
            try { 
                int x = arr[-1];
                System.out.println(x);
            }
            catch(Exception e){
                System.out.println(e);
            }
        }
        catch(InputMismatchException x){

            System.out.println(x + " Entered an incorrect Input man");
        }
       
        finally{
            System.out.println("Execution continue");
        }
    }
}
