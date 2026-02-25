public class q42{
    public static void main(String[] args){
        try{
            int x=Integer.parseInt("abc");
        }catch(NumberFormatException e){
            System.out.println("NumberFormatException");
        }
    }
}