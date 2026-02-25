import java.util.Scanner;
public class q2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean p=true;
        if(n<=1)p=false;
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){p=false;break;}
        }
        if(p)System.out.println("Prime");
        else System.out.println("Not Prime");
    }
}