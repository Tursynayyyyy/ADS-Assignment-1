import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class task7 {
    static long calls=0;

    public static void combinations(int n,int k,int start,String current, List<String> result){
        calls++;

        if(k==0){
            result.add("{" +current+"}");
            return;
        }

        if(start>n||(n-start+1)<k){
            return;
        }

        String next=current.isEmpty() ? String.valueOf(start) : current+","+ start;
        combinations(n,k-1,start+1,next,result);

        combinations(n,k,start+1,current,result);
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextInt()) return;
        int n=sc.nextInt();
        if(!sc.hasNextInt()) return;
        int k=sc.nextInt();

        if(n<0||k<0||k>n){
            System.out.println("Error: must satisfy 0 <= k <=n");
            return;
        }

        calls=0;
        List<String>result=new ArrayList<>();
        combinations(n,k,1,"",result);

        System.out.println(result.size()+" subsets: "+String.join(" ",result));
        System.out.println("Calls: "+ calls);
    }
}
