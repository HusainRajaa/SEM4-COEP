import java.util.*;

class patterns {
    void p1(){
        for(int i=1;i<=5;i++){
            for(int j=0;j<i;j++)
            System.out.print(" * ");
            System.out.println();
        }
    }
    void p2(){
        int a  = 1;
        for(int i=1;i<=5;i++){
            for(int j=0;j<i;j++)
            System.out.print(a++ + " ");
            System.out.println();
        }
        
    }

    
    void p3(){
        for(int i=1;i<=5;i++){
            for(int j=0;j<i;j++)
                System.out.print(i + " ");
            System.out.println();
        }
    }
     void p4(){
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++)
                System.out.print(j + " ");
            System.out.println();
        }
    }
    void p5(){
        for(int i=5;i>=1;i--){
            for(int j=0;j<i;j++)
                System.out.print(" * ");
            System.out.println();
        }
    }
    void p8(){
        for(int i=1;i<=5;i++){
            for(int s=1;s<=5-i;s++) System.out.print("  ");
            for(int j=1;j<=i;j++) System.out.print("* ");
            System.out.println();
        }
    
    }

    void p9(){

    for(int i=1;i<=5;i++){

        for(int s=1;s<=5-i;s++) 
        System.out.print(" ");
        for(int j=1;j<=i;j++)
        System.out.print("* ");
       
        
        System.out.println();
    }
    for(int i=1;i<=5;i++){
        for(int s=1;s<=0+i;s++) 
        System.out.print(" ");


        for(int j=i;j<=4;j++)
        System.out.print("* ");
        
        
       
        
        System.out.println();
    }
    

}


    public static void main(String args[]){
        patterns P1 = new patterns();
       
        P1.p9();
        
        
    }
}