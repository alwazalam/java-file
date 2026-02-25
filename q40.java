import java.util.ArrayList;
public class q40{
    public static void main(String[] args){
        ArrayList<Integer> a=new ArrayList<>();
        a.add(1);a.add(2);
        a.set(1,5);
        a.remove(0);
        a.clear();
        System.out.println(a.size());
    }
}