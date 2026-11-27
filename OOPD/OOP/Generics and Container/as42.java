abstract class GameCharacter {
    String name;

    GameCharacter(String name) {
        this.name = name;
    }

    abstract void attack();

    final void respawn() {
        System.out.println(name + " has respawned");
    }
}

class Warrior extends GameCharacter implements Runnable {
    Warrior(String name) {
        super(name);
    }

    void attack(){
        System.out.println(name + " fights with a sword");

    }

    public void run() {
        
        attack();
        respawn();
    }
}

class Mage extends GameCharacter implements Runnable {
    Mage(String name) {
        super(name);
    }

    void attack()  {

        try {
        System.out.println(name + " attacks using magic");

        Thread.sleep(400);
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void run() {
        attack();
        respawn();
    }
}

public class as42 {
    public static void main(String[] args) {

        Runnable warriorTask = new Warrior("Arthur");
        Runnable mageTask = new Mage("Merlin");

        Thread t1 = new Thread(warriorTask);
        Thread t2 = new Thread(mageTask);

try {
        t1.start();
        t2.start();
} 
catch(Exception e){
    System.out.println(e);
}
    }
}