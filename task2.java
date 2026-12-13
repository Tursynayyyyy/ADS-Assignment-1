import java.util.Scanner;
public class task2 {
    static long calls=0;
    public static void readArray(Scanner sc, int[] arr, int index){
        if(index==arr.length){
            return;
        }
        arr[index]=sc.nextInt();
        readArray(sc, arr, index +1);
    }
public static int findMax(int[]arr, int index){
        calls++;

        if (index==arr.length-1){
            return arr[index];
        }
        int maxOfRest=findMax(arr,index+1);
        return Math.max(arr[index],maxOfRest);
}
public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextInt()) return;
        int n=sc.nextInt();

        if (n<=0){
            System.out.println("Error: Array size must be >0");
            return;
        }

        int[]arr=new int[n];
        readArray(sc,arr,0);
        calls=0;
        int result=findMax(arr,0);
        System.out.println(result);
        System.out.println("Calls: "+calls);
    }
}

