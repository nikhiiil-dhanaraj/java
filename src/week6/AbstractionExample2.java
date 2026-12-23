package week6;
abstract class shape {
    abstract void area();
}
class Rectangle extends shape {

    @Override
    void area() {
        System.out.println(10 * 20);
    }
}
class square extends shape {

    @Override
    void area() {
        System.out.println(10 * 10);
    }
}
public class AbstractionExample2 {
}
