public class q47{
    public static void main(String[] args){
        try{
            try{
                int a=5/0;
            }catch(ArithmeticException e){
                System.out.println("Inner");
            }
        }catch(Exception e){
            System.out.println("Outer");
        }
    }
}