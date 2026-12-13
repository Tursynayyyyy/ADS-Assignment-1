import java.util.Scanner;

public class task3 {
    static long linearCalls=0;
    static long fastCalls=0;

    public static long powerLinear(long a,long n,long m){
        linearCalls++;
        if(m==1) return 0;
        if(n==0)return 1%m;
        return ((a%m)*powerLinear(a,n-1,m))%m;
    }
    public static long powerFast(long a, long n,long m){
        fastCalls++;
        if(m==1) return 0;
        if(n==0)return 1%m;

        long half=powerFast(a,n/2,m);
        long halfSquared=(half*half)%m;

        if(n%2==0){
            return halfSquared;
        }else{
            return((a%m)*halfSquared)%m;
        }
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        if(!sc.hasNextLong()) return;
        long a=sc.nextLong();
        long n=sc.nextLong();
        long m=sc.nextLong();

        if(n<0||m<=0){
            System.out.println("Error: n must be >=0 and m must be >0");
            return;
        }
        long base=((a%m)%m);

        fastCalls=0;
        long resFast= powerFast(base, n, m);
        System.out.println("Fast power result: " + resFast + "( calls; "+ fastCalls +")");

        if(n<=10000){
            linearCalls=0;
            long resLinear= powerLinear(base,n,m);
            System.out.println("Linear power result: "+ resLinear +"(calls: "+linearCalls + ")");
        }else{
            System.out.println("Linear power: StackOverflowError (n is too large)");
        }
    }
}
