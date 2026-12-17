package week4;

class Dad{
    int height(){
        return 510;
    }
}
class Son extends Dad{
    int height(){
        return 6;
    }

}
public class inheritanceEx {
    public static void main(String[] args) {
        Son obj= new Son();
        System.out.println(obj.height());
    }
}

/*
Inheritance
acquiring properties & methods from 1 class to
another class
total:5
single
multi level
Hierarchial

java doesn't support Multiple & Hybrid
 */