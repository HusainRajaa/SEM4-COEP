import java.util.*;

// 1. Generic Box

// Create:

// Box<T>

// Methods:

// store(T item)
// getItem()

// Then store:

// Integer
// String
// Dog object

class Box<T> { 
    T item;
    void store(T item){
        this.item = item;
    }
    T getItem(){
        System.out.println(item);
        return item;
    }
}


class B {
    public static void main(String args[]){
      Box<String> b = new Box<String>();
      b.store("Husain");
      b.getItem();
      b.store("Raja");
      b.getItem();


    }
}