import java.util.*;
public class rotate_array {
    void Reverse(int nums[],int s,int e){
        while(e>s){
            int temp=nums[s];
            nums[s]=nums[e];
            nums[e]=temp;
            s++;
            e--;
        }

    }
    void rotatearray(int[] nums,int k){
        int n=nums.length;
        k=k%n;
        Reverse(nums,0,n-1);
        Reverse(nums,0,k-1);
        Reverse(nums,k,n-1);
    }
    public static void main(String[] args) {
        rotate_array r=new rotate_array();
        int[] nums={1,2,3,4,5,6,7};
        int k=3;
        r.rotatearray(nums,k);
        System.out.println(Arrays.toString(nums));
    }}

