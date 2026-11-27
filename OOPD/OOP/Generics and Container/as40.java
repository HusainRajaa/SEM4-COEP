final class HRDepartment {
    void managePersonnel() {
        System.out.println("HR Department : ");
    }
}

abstract class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }



    abstract void work();
}

class Developer extends Employee {
    Developer(String name) {
        super(name);
    }

    void work() {
        System.out.println(name + " is writing  code.");
   
   
    }
}

class Manager extends Employee {
    Manager(String name) {
        super(name);
    }



    void work() {
        System.out.println(name + " is Managing team tasks.");
    }
}

class Intern extends Employee {
    Intern(String name) {
        super(name);
    }

    void work() {
        System.out.println(name + " is  assisting on  a project.");
    }
}

public class as40 {
    public static void main(String[] args) {
        HRDepartment hr = new HRDepartment();
        hr.managePersonnel();

        Employee dev = new Developer("raj");
        Employee mgr = new Manager("husain");
        Employee intern = new Intern("krish");

        dev.work();
        mgr.work();
        intern.work();
    }
}