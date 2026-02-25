public class q39{
    public static void main(String[] args){
        String s="a,b,c";
        String[] p=s.split(",");
        for(String x:p)System.out.println(x);
        System.out.println(s.endsWith("c"));
    }
}