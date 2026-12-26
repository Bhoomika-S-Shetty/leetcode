import java.util.*;
public class Bubble_Sort {
    public int[] bubbleSort(int[] nums){
        for(int i=nums.length-1;i>=0;i--){
            boolean isSwapped=false;
            for(int j=0;j<i;j++){
                if(nums[j]>nums[j+1]){
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                    isSwapped=true;
                }
            }
                if(!isSwapped){
                    break;
                }
        }
        return nums;
    }
    public static void main(String[] args) {
        Bubble_Sort b=new Bubble_Sort();
        int[] nums={4,7,2,9,5};
        int[] result=b.bubbleSort(nums);
        System.out.println(Arrays.toString(result));
    }}

