interface Shape{double area();}
class Circle implements Shape{
    double r=2;
    public double area(){return 3.14*r*r;}
}
class Rectangle implements Shape{
    double l=2,b=3;
    public double area(){return l*b;}
}
public class q51{
    public static void main(String[] args){
        System.out.println(new Circle().area());
        System.out.println(new Rectangle().area());
    }
}