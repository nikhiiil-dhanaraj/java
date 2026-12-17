package week5;

class worker{
    int id;
    String name;

    public worker(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class InstanceOfExample {
    static void main(String[] args) {



    }
}
/*
    Polymorphism
    CompileTime Polymorphism(method over loading)
    Runtime Polymorphism(method overriding)
    CompileTime Polymorphism(method overloading)
    ---------------------------------
    same class
    method name should be same
    return type should be same
    no of parameters should be different
    -----------------------------------
    Runtime Polymorphism(method overriding)
    ___________________________________
    multiple classes
    method name should be same
    return type should be same
    no of parameters should be same
     */