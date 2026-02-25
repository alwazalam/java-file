class A1{void a(){System.out.println("A");}}
class B1 extends A1{void b(){System.out.println("B");}}
class C1 extends B1{void c(){System.out.println("C");}}
public class q25{
    public static void main(String[] args){
        C1 obj=new C1();
        obj.a();obj.b();obj.c();
    }
}