package I_InterfaceSegregation;

public class Robot implements  Workable{
    @Override
    public void work() {
        System.out.println("robot working");
    }
}
