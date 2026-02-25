interface X{void a();}
interface Y{void b();}
class Z implements X,Y{
    public void a(){System.out.println("A");}
    public void b(){System.out.println("B");}
}
public class q27{
    public static void main(String[] args){
        Z obj=new Z();
        obj.a();obj.b();
    }
}