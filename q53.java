interface I{
    default void show(){System.out.println("Default");}
}
class D4 implements I{
    public void show(){System.out.println("Override");}
}
public class q53{
    public static void main(String[] args){
        new D4().show();
    }
}