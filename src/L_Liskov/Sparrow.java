package L_Liskov;

public class Sparrow extends Bird implements Flyable{
    public void fly(){
        System.out.println("sparrow is flying");
    }
}
