package searchingsort;
import java.util.*;

public class LinerSearch {
    static int search(int []arr , int target){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return i;
            }
            
        }
        
        return -1;
    }
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the size of array");
        int[]arr=new int[in.nextInt()];
        System.out.println("Enter the values in array");
        for(int i=0;i<arr.length;i++){
             arr[i]=in.nextInt();
           
        }
        System.out.println("Enter the target to search");
       int ans=search(arr, in.nextInt());
       System.out.println( "Postion of array "+ans);
       in.close();

    }
    
}
