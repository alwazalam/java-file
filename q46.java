public class q46{
    static void check(int age){
        if(age<18)throw new ArithmeticException("Not allowed");
    }
    public static void main(String[] args){
        try{check(10);}catch(Exception e){System.out.println(e.getMessage());}
    }
}