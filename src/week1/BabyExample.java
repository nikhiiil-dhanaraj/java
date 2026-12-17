package WEEK1;

class Baby {
    String name;
    int age;
    void cry(){
        System.out.println("baby is crying");
    }
}
public class BabyExample {
    public static void main(String[] args){
        Baby obj = new Baby();
        System.out.println(obj.name);
    }
}

