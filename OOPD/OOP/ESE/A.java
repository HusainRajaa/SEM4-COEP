import java.util.*;

class Animal {
     protected String sound = "animal";

     String viewsound(){
        System.out.println(sound);
        return sound;
     }

}

class dog extends Animal{
     sound  = "Bhau"; //gives compilation error
      
    
}

class cat extends Animal{
    cat()
    {
        sound = "Meow";
        }
}



class AnimalCareTaker<T extends Animal>{
ArrayList<T> animalList = new ArrayList<T>();

void storeAnimals(T obj){
    animalList.add(obj);
    
}

void viewAnimals(){
    for(T obj : animalList){
        obj.viewsound();
    }

}

}


class A {
    public static void main(String args[]){
        cat c = new cat();
        dog d = new dog();
    
      AnimalCareTaker<Animal> obj = new AnimalCareTaker<Animal>();
      obj.storeAnimals(c);
      obj.storeAnimals(d);
      obj.viewAnimals();

    }
}