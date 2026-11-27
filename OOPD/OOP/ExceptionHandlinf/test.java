public class Test {
    static int fun() {
        try {
            return 10;
        } finally {
            System.out.println("Finally");
        }
    }

    public static void main(String[] args) {
        System.out.println(fun());
    }
}

// husainraja@Husains-MacBook-Air ExceptionHandlinf % java test.java
// Finally
// 10
// husainraja@Husains-MacBook-Air ExceptionHandlinf % 