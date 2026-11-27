public class finaly {
    public static void main(String[] args) {
        try {
            String s  = null;
            s.length();

            int x = 10 / 0;
        } 
        catch(Exception e){
            System.out.println(e);
        }
        
        finally {
            System.out.println("Finally");
        }
    }
}