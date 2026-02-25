class Base{void show(){System.out.println("Base");}}
class D1 extends Base{}
class D2 extends Base{}
public class q26{
    public static void main(String[] args){
        new D1().show();
        new D2().show();
    }
}