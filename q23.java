class Parent{
    void show(){System.out.println("Parent");}
}
class Child extends Parent{
    void show(){System.out.println("Child");}
}
public class q23{
    public static void main(String[] args){
        Child c=new Child();
        c.show();
    }
}