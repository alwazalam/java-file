import java.util.Scanner;
public class q20{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int p=0,n=0,z=0,x;
        char ch;
        do{
            x=sc.nextInt();
            if(x>0)p++;
            else if(x<0)n++;
            else z++;
            ch=sc.next().charAt(0);
        }while(ch=='y');
        System.out.println(p+" "+n+" "+z);
    }
}