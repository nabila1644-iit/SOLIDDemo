package O_OpenClosed;

public class Square implements Shape{
    double side;
    Square(double s){
        this.side=s;
    }

    @Override
    public double area() {
        return side*side;
    }
}
