package searchingsort;

import java.util.Scanner;

public class BinarySearch {
    
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the size of array");
        int[]arr=new int[in.nextInt()];
        System.out.println("Enter the values in array");
        for(int i=0;i<arr.length;i++){
            arr[i]=in.nextInt();
            
        }
        System.out.println("Enter the target to search");
        boolean ans=search(arr, in.nextInt());
        System.out.println( "Postion of array "+ans);
        in.close();
    }
    static boolean search(int []arr,  int target){
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            int mid=low+(low+high)/2;
            if(target==mid){
                return true;

            }
            else if(target<mid){
                high=high-1;
            }
            else low =mid+1;

        }
        return false;
    }
    
}
