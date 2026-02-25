class MyException extends Exception{
    MyException(String s){super(s);}
}
public class q50{
    public static void main(String[] args){
        try{
            throw new MyException("Custom Exception");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}