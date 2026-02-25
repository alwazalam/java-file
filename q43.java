public class q43{
    public static void main(String[] args){
        try{
            int[] a=new int[2];
            System.out.println(a[5]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("ArrayIndexOutOfBoundsException");
        }
    }
}