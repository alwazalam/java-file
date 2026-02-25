class T{
    void m() throws Exception{
        throw new Exception("Error");
    }
}
public class q48{
    public static void main(String[] args){
        try{
            new T().m();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}