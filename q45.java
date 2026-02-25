public class q45{
    public static void main(String[] args){
        try{
            int[] a=new int[2];
            a[5]=1;
        }catch(ArithmeticException e){
            System.out.println("Arithmetic");
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array Error");
        }
    }
}