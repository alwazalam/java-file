interface A3{void a();}
interface B3{void b();}
class C3 implements A3,B3{
    public void a(){System.out.println("A");}
    public void b(){System.out.println("B");}
}
public class q52{
    public static void main(String[] args){
        C3 obj=new C3();
        obj.a();obj.b();
    }
}