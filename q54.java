interface Test{void display();}
class Demo implements Test{
    public void display(){System.out.println("Interface Ref");}
}
public class q54{
    public static void main(String[] args){
        Test t=new Demo();
        t.display();
    }
}