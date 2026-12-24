interface a1{
    void bike();
    void speed();
}
interface b1{
    void mobile();    
    void bike();      
}
class child implements a1,b1{
    public void bike(){
        System.out.println("Child Bike");
    }
    public void speed(){
        System.out.println("Child Speed");
    }
    public void mobile(){
        System.out.println("Child Mobile");
    }
}
public class multiple {
    public static void main(String[] args){
        child c = new child();
        c.bike();
        c.speed();
        c.mobile();
    }
}