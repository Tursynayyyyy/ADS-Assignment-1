import java.util.Scanner;

public class task4 {
    static long calls=0;

    public static long G(long p, long q,long n){
        calls++;
        if(n==0) return p;
        if(n==1) return q;
        return G(p, q, n-1)+G(p,q,n-2);
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextLong())return;
        long p=sc.nextLong();
        long q=sc.nextLong();
        int n=sc.nextInt();

        if(n<0){
            System.out.println("Error: n must be >=0");
            return;
        }

        calls=0;
        long result=G(p,q,n);
        System.out.println(result +" (calls: "+calls+")");
    }
}
