package O_OpenClosed;

public class Circle implements Shape{
    double radius;
    Circle(double r){
        this.radius=r;
    }

    @Override
    public double area() {
        return 3.14*radius*radius;
    }
}
