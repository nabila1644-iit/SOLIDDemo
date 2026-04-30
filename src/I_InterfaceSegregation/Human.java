package I_InterfaceSegregation;

public class Human implements Workable,Sleepable,Eatable{
    @Override
    public void eat() {
        System.out.println("human eating");
    }

    @Override
    public void sleep() {
        System.out.println("human sleeping");
    }

    @Override
    public void work() {
        System.out.println("human working");
    }
}
