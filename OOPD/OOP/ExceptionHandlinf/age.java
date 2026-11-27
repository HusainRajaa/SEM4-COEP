import java.util.*;
class AgeError extends RuntimeException {
     AgeError(String msg){
        super(msg);
     }
}

class age {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
      
       
            while(true){
         try {
            System.out.println("Enter ur Age : ");
            int age = sc.nextInt();
            if(age < 18){
                int a=0;
                int b = 3/a;
                throw new AgeError("Age Invslid for Voting");
            }
             
             System.out.println("done");
             break;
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
         catch(AgeError ae){
            System.out.println(ae);
        }
        catch(Exception ae){
            System.out.println(ae);
        }
       
        finally{
          System.out.println("Exec continued");  
        }
    }
}
}