public class q7{
    public static void main(String[] args){
        for(int n=1;n<=50;n++){
            boolean p=n>1;
            for(int i=2;i<=Math.sqrt(n);i++){
                if(n%i==0){p=false;break;}
            }
            if(p)System.out.print(n+" ");
        }
    }
}