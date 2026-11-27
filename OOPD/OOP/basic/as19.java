import java.util.*;
class Calculator {
    static int add(int a , int b){
    return (a+b);
}
    static int sub(int a, int b){

    return (a-b);}

    static double multiply(double a, double b){
    return (a*b);
}
    static double divide(double a, double b){
        return (a/b);
}
    static double increment(double a){
    return ++a;
}
    static double decrement(double a){
    return --a;

}
static double modulus(double a, double b){
        return (a % b);
}
static double operation(double a, double b, double c, double d){
    return ( a * b - c/d);

}

}


class as19 { 
    public static void main(String[] args){

        System.out.println(Calculator.add(12,12));
        System.out.println(Calculator.sub(12,2));
        System.out.println(Calculator.multiply(12,12));
        System.out.println(Calculator.divide(120,12));
        System.out.println(Calculator.modulus(120.5,12.4));

        System.out.println(Calculator.increment(12.90));
        System.out.println(Calculator.decrement(32.90));
        System.out.println(Calculator.operation(23,3,23,1));
        
    }
}