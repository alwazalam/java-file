class A{
    void add(int a,int b){System.out.println(a+b);}
    void add(int a,int b,int c){System.out.println(a+b+c);}
}
public class q22{
    public static void main(String[] args){
        A obj=new A();
        obj.add(2,3);
        obj.add(1,2,3);
    }
}