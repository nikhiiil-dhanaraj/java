package week6;
//abstract method
//concrete method(implementation)
abstract class joel{
    abstract void carEngine();
    void brake(){
        System.out.println("I know brakes");

    }
}
class teja extends joel{
    @Override
    void carEngine() {
        System.out.println("bmw car engine");
    }
}
public class AbstractionExample {
    public static void main(String[] args) {
        joel obj = new teja();
        obj.carEngine();
        obj.brake();
    }
}
/*
Abstraction-2 types
abstract class
interface

hiding implementation,showing only essential parts

Note:
if there is 1 abstract class or 1 interface
there should be atleast 1 class which implements it

--------------------
abstract class

can have instance variables
contain constructor
supports only single inheritance
uses extends keyword
can have abstract or concrete methods
instance & static variable
cannot create object
 ________________________
 interface
 only public static final variable
 no constructor
 supports multiple inheritance
 uses implements keyword
 can have abstract & private,default.static methods
 constants only
 cannot create object

 */