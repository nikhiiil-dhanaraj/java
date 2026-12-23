package week6;
abstract class vijayshankar{
    abstract void helicoptershot();
    void flick(){
        System.out.println("i know flick");
    }
}
class Dhoni extends vijayshankar{


    @Override
    void helicoptershot() {
        System.out.println("i know helicoptershot");
    }
}
public class CricketExample {
    static void main(String[] args) {
        vijayshankar obj = new Dhoni();
        obj.helicoptershot();
        obj.flick();
    }
}
