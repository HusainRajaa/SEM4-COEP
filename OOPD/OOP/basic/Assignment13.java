import java.util.*;

class Assignment13{
    public static void main(String args[]){
        System.out.println("Enter the number");
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int tmp = a , ans = 0, rem;
        while(a > 0){
            rem = a % 10;
            ans += rem;
            a = a/10;
        }
        System.out.println(ans);
    }
}