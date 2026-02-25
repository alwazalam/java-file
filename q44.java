public class q44{
    public static void main(String[] args){
        try{
            int a=5/0;
        }catch(Exception e){
            System.out.println("Catch");
        }finally{
            System.out.println("Finally");
        }
    }
}