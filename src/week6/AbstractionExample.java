package week6;
abstract class varun{
    abstract void carEngine();
    void brake(){
        System.out.println("I know brakes");
    }

}
class baswa extends varun{
    void carEngine(){
        System.out.println("bmw car Engine");
    }

}

public class AbstractionExample {
    public static void main(String[] args) {
        varun obj=new baswa();
        obj.carEngine();
        obj.brake();
    }
}
/*
abstraction 2 types
abstract class
interface

hiding implementation,showing only essential parts
 */