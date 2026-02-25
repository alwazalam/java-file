interface P5{void show();}
class Q5 implements P5{
    public void show(){System.out.println("Runtime Polymorphism");}
}
public class q55{
    public static void main(String[] args){
        P5 obj=new Q5();
        obj.show();
    }
}