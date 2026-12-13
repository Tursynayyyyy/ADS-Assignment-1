import java.util.Scanner;
public class Task1 {
static long calls=0;

public static long sumDigits(long n, int b){
    calls++;
    if(n<0){
        return sumDigits(-n,b);
    }

    if(n==0){
        return 0;
    }

    return(n%b)+sumDigits(n/b,b);
}
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    if(!sc.hasNextLong()) return;
    long n=sc.nextLong();
    if(!sc.hasNextInt()) return;
    int b=sc.nextInt();

    if(b<2){
        System.out.println("Error: Base b must be >=2");
        return;
    }

    calls=0;
    long result=sumDigits(n,b);
    System.out.println(result);
    System.out.println("Calls: "+ calls);
}
}
