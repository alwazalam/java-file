class A2{void show(){System.out.println("A");}}
class B2 extends A2{void show(){System.out.println("B");}}
public class q49{
    public static void main(String[] args){
        A2 obj=new B2();
        obj.show();
    }
}