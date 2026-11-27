// You are developing a library management system and need to implement a
// generic class Library<T> that can store books, journals, or magazines.Implement
// the generic class Library<T>.Ensure that only objects of type Book, Journal, or
// Magazine can be added. Add a method getItems() that returns all stored items.

import java.util.*;

class LibraryItem<T> {
    T obj;
    LibraryItem(T obj){
        this.obj = obj;
    }


}

class Library<T>  {

    ArrayList<T> obj;

    Library(T obj){
        this.obj = obj;
    }

    void getItems(){
        for( T i : obj ){
            Sytem.out.println(i.get());
        }
    }



}
class B {
    public static void main(String args[]){
      

        

    }
}