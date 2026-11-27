import java.util.ArrayList;
import java.util.List;

abstract class Media {
    String title;
    Media(String title){

         this.title = title;
    }

    public String toString(){

         return this.getClass().getSimpleName() + ": " + title;
         
          }
}

class Book extends Media {
     Book(String title) {
         super(title);
          } 
     }



class Journal extends Media { 
    
    Journal(String title) {
         super(title); 
         
         } 
    
    }
class Magazine extends Media { 
    Magazine(String title) {
         super(title); 
         }
    
     }

class Library<T extends Media> {
    private List<T> items = new ArrayList<>();

    public void addItem(T item) {
        items.add(item);
    }

    public List<T> getItems() {
        return items;
    }
}


public class as37 {
    public static void main(String[] args) {
        Library<Media> library = new Library<>();
        library.addItem(new Book("Java"));
        library.addItem(new Journal("Nature"));
        library.addItem(new Magazine("Geography"));

        System.out.println("Stored Items:");
        for (Media item : library.getItems()) {
            System.out.println(item);
        }
    }
}

// Thinds used : firstly I made the classes media and its subclasses 
// Then I made a generic class that uses the upperBound technique to allow onyl the subtypes
// of the Media Class ( book, journal, magazines)