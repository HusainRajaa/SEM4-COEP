import java.util.*;

class A {
    public static void main(String args[]){
        ArrayList<String> a1 = new ArrayList<>();
        ArrayList<Integer> a2 = new ArrayList<>();
        a1.add("Orange");
        a1.add("apple");
        a1.add("Mango");

        System.out.println(a1);

        a1.remove("Orange");
        a1.remove(1);

        System.out.println(a1);



        a1.set(0,"Lichy");

        System.out.println(a1);


        Vector<Integer> v1 = new Vector<>();
        v1.add(23);
        v1.add(10);
        v1.add(32);
         System.out.println(v1);
        v1.remove(0);
        System.out.println(v1);


     Set<Double> s1 = new HashSet<>();
     s1.add(23.5);
     s1.add(24.5);



     System.out.println(s1);

     s1.remove(23.5);
      System.out.println(s1);




v1.clear();
a1.clear();
a1.clear();



    }
}