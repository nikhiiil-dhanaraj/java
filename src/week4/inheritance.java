package week4;
class grandfather{
    int height(){
        return 0;
    }
}
class father extends grandfather{

}
class sons extends father{

}
public class inheritance {
    static void main(String[] args){
        sons obj = new sons();
    }
}
